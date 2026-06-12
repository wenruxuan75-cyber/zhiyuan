package com.example.zhiyuan.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.zhiyuan.entity.UserVolunteer;

import java.util.List;

public interface UserVolunteerService extends IService<UserVolunteer> {

    List<UserVolunteer> listByUserId(Long userId);

    void addVolunteer(Long userId, Long collegeId, Long majorId, String volunteerType, String batch);

    void removeVolunteer(Long id, Long userId);

    void updateSortNum(Long id, Integer sortNum, Long userId);

    void submitVolunteers(Long userId);

    List<UserVolunteer> recommendVolunteers(Long userId, Integer rushRatio, Integer stableRatio, Integer guaranteeRatio);

    /**
     * 风险检测
     * @return 风险提示列表
     */
    List<String> checkRisk(Long userId);
}
