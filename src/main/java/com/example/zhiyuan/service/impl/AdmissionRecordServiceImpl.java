package com.example.zhiyuan.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.zhiyuan.entity.AdmissionRecord;
import com.example.zhiyuan.mapper.AdmissionRecordMapper;
import com.example.zhiyuan.service.AdmissionRecordService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service
public class AdmissionRecordServiceImpl extends ServiceImpl<AdmissionRecordMapper, AdmissionRecord> implements AdmissionRecordService {

    @Resource
    private AdmissionRecordMapper admissionRecordMapper;

    @Override
    public IPage<AdmissionRecord> listByCondition(int pageNum, int pageSize, Long collegeId, Long majorId, Integer year) {
        return admissionRecordMapper.selectPageWithDetail(new Page<>(pageNum, pageSize), collegeId, majorId, year);
    }

    @Override
    public List<AdmissionRecord> listWithDetail() {
        return admissionRecordMapper.selectListWithDetail();
    }
}
