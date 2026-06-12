package com.example.zhiyuan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.zhiyuan.entity.*;
import com.example.zhiyuan.mapper.UserVolunteerMapper;
import com.example.zhiyuan.service.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserVolunteerServiceImpl extends ServiceImpl<UserVolunteerMapper, UserVolunteer> implements UserVolunteerService {

    @Resource
    private UserVolunteerMapper userVolunteerMapper;

    @Resource
    private SysUserService sysUserService;

    @Resource
    private AdmissionRecordService admissionRecordService;

    @Resource
    private SysConfigService sysConfigService;

    @Override
    public List<UserVolunteer> listByUserId(Long userId) {
        return userVolunteerMapper.selectByUserIdWithDetail(userId);
    }

    @Override
    public void addVolunteer(Long userId, Long collegeId, Long majorId, String volunteerType, String batch) {
        long count = count(new LambdaQueryWrapper<UserVolunteer>()
                .eq(UserVolunteer::getUserId, userId)
                .eq(UserVolunteer::getStatus, 0));
        int maxVolunteer = "本科".equals(batch) ?
                Integer.parseInt(sysConfigService.getConfigValue("max_volunteer_benke")) :
                Integer.parseInt(sysConfigService.getConfigValue("max_volunteer_zhuanke"));

        if (count >= maxVolunteer) {
            throw new RuntimeException("已达到志愿数量上限");
        }

        long duplicate = count(new LambdaQueryWrapper<UserVolunteer>()
                .eq(UserVolunteer::getUserId, userId)
                .eq(UserVolunteer::getCollegeId, collegeId)
                .eq(UserVolunteer::getMajorId, majorId)
                .eq(UserVolunteer::getStatus, 0));
        if (duplicate > 0) {
            throw new RuntimeException("该志愿已存在，不可重复添加");
        }

        List<UserVolunteer> last = list(new LambdaQueryWrapper<UserVolunteer>()
                .eq(UserVolunteer::getUserId, userId)
                .eq(UserVolunteer::getStatus, 0)
                .orderByDesc(UserVolunteer::getSortNum)
                .last("LIMIT 1"));
        int maxSortNum = last.isEmpty() ? 0 : last.get(0).getSortNum();

        UserVolunteer volunteer = new UserVolunteer();
        volunteer.setUserId(userId);
        volunteer.setCollegeId(collegeId);
        volunteer.setMajorId(majorId);
        volunteer.setSortNum(maxSortNum + 1);
        volunteer.setVolunteerType(volunteerType);
        volunteer.setBatch(batch);
        volunteer.setStatus(0);
        save(volunteer);
    }

    @Override
    public void removeVolunteer(Long id, Long userId) {
        UserVolunteer volunteer = getById(id);
        if (volunteer != null && volunteer.getUserId().equals(userId) && volunteer.getStatus() == 0) {
            removeById(id);
        } else {
            throw new RuntimeException("无权删除此志愿");
        }
    }

    @Override
    public void updateSortNum(Long id, Integer sortNum, Long userId) {
        UserVolunteer volunteer = getById(id);
        if (volunteer != null && volunteer.getUserId().equals(userId) && volunteer.getStatus() == 0) {
            volunteer.setSortNum(sortNum);
            updateById(volunteer);
        }
    }

    @Override
    public void submitVolunteers(Long userId) {
        List<UserVolunteer> volunteers = list(new LambdaQueryWrapper<UserVolunteer>()
                .eq(UserVolunteer::getUserId, userId)
                .eq(UserVolunteer::getStatus, 0));
        for (UserVolunteer v : volunteers) {
            v.setStatus(1);
            updateById(v);
        }
    }

    @Override
    public List<UserVolunteer> recommendVolunteers(Long userId, Integer rushRatio, Integer stableRatio, Integer guaranteeRatio) {
        SysUser user = sysUserService.getById(userId);
        if (user == null || user.getRankNum() == null || user.getScore() == null) {
            throw new RuntimeException("请先完善高考信息（分数、位次）");
        }

        int userRank = user.getRankNum();
        int userScore = user.getScore();
        String subjectType = user.getSubjectType();

        if (rushRatio == null) rushRatio = Integer.parseInt(sysConfigService.getConfigValue("recommend_rush_ratio"));
        if (stableRatio == null) stableRatio = Integer.parseInt(sysConfigService.getConfigValue("recommend_stable_ratio"));
        if (guaranteeRatio == null) guaranteeRatio = Integer.parseInt(sysConfigService.getConfigValue("recommend_guarantee_ratio"));

        List<AdmissionRecord> records = admissionRecordService.listWithDetail();

        Map<String, List<AdmissionRecord>> groupMap = records.stream()
                .collect(Collectors.groupingBy(r -> r.getCollegeId() + "_" + r.getMajorId()));

        List<UserVolunteer> result = new ArrayList<>();
        int currentYear = java.time.Year.now().getValue();

        for (Map.Entry<String, List<AdmissionRecord>> entry : groupMap.entrySet()) {
            List<AdmissionRecord> groupRecords = entry.getValue();
            AdmissionRecord first = groupRecords.get(0);

            double weightedRank = 0, weightedScore = 0;
            double totalWeight = 0;
            for (AdmissionRecord r : groupRecords) {
                int yearDiff = currentYear - r.getYear();
                double weight = 1.0 / (Math.abs(yearDiff) + 1);
                if (r.getMinRank() != null) {
                    weightedRank += r.getMinRank() * weight;
                    weightedScore += (r.getMinScore() != null ? r.getMinScore() : 0) * weight;
                    totalWeight += weight;
                }
            }
            if (totalWeight == 0) continue;
            double avgRank = weightedRank / totalWeight;
            double avgScore = weightedScore / totalWeight;

            // 分数硬过滤：录取均分与用户分差超过60分直接排除
            if (Math.abs(avgScore - userScore) > 60) continue;

            String type;
            if (avgRank > userRank * 1.15) {
                type = "冲";
            } else if (avgRank >= userRank * 0.85) {
                type = "稳";
            } else {
                type = "保";
            }

            UserVolunteer v = new UserVolunteer();
            v.setCollegeId(first.getCollegeId());
            v.setMajorId(first.getMajorId());
            v.setVolunteerType(type);
            v.setCollegeName(first.getCollegeName());
            v.setMajorName(first.getMajorName());
            result.add(v);
        }

        List<UserVolunteer> rushList = result.stream().filter(v -> "冲".equals(v.getVolunteerType())).collect(Collectors.toList());
        List<UserVolunteer> stableList = result.stream().filter(v -> "稳".equals(v.getVolunteerType())).collect(Collectors.toList());
        List<UserVolunteer> guaranteeList = result.stream().filter(v -> "保".equals(v.getVolunteerType())).collect(Collectors.toList());

        int totalRatio = rushRatio + stableRatio + guaranteeRatio;
        int total = result.size();
        int rushCount = totalRatio == 0 ? 0 : (int) Math.ceil(total * rushRatio * 1.0 / totalRatio);
        int stableCount = totalRatio == 0 ? 0 : (int) Math.ceil(total * stableRatio * 1.0 / totalRatio);

        List<UserVolunteer> finalResult = new ArrayList<>();
        finalResult.addAll(rushList.subList(0, Math.min(rushCount, rushList.size())));
        finalResult.addAll(stableList.subList(0, Math.min(stableCount, stableList.size())));
        finalResult.addAll(guaranteeList);

        for (int i = 0; i < finalResult.size(); i++) {
            finalResult.get(i).setSortNum(i + 1);
        }

        return finalResult;
    }

    @Override
    public List<String> checkRisk(Long userId) {
        List<String> risks = new ArrayList<>();
        List<UserVolunteer> volunteers = listByUserId(userId);

        if (volunteers.isEmpty()) {
            risks.add("尚未填报任何志愿");
            return risks;
        }

        boolean hasGuarantee = volunteers.stream().anyMatch(v -> "保".equals(v.getVolunteerType()));
        if (!hasGuarantee) {
            risks.add("⚠ 滑档风险：没有保底志愿，建议增加保底院校，确保兜底");
        }

        long rushCount = volunteers.stream().filter(v -> "冲".equals(v.getVolunteerType())).count();
        long total = volunteers.size();
        if (rushCount > total * 0.5) {
            risks.add("⚠ 扎堆风险：冲刺志愿占比过高（" + (rushCount * 100 / total) + "%），建议分层填报");
        }

        if (risks.isEmpty()) {
            risks.add("✓ 志愿方案风险较低，填报合理");
        }

        return risks;
    }
}
