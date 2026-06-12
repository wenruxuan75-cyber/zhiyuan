package com.example.zhiyuan.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.zhiyuan.entity.AdmissionRecord;
import java.util.List;

public interface AdmissionRecordService extends IService<AdmissionRecord> {

    IPage<AdmissionRecord> listByCondition(int pageNum, int pageSize, Long collegeId, Long majorId, Integer year);

    List<AdmissionRecord> listWithDetail();
}
