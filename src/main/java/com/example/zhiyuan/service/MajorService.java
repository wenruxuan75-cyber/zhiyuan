package com.example.zhiyuan.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.zhiyuan.entity.Major;

public interface MajorService extends IService<Major> {

    IPage<Major> listByCondition(int pageNum, int pageSize, String name, Long collegeId, String subjectType);
}
