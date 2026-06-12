package com.example.zhiyuan.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.zhiyuan.entity.College;

public interface CollegeService extends IService<College> {

    IPage<College> listByCondition(int pageNum, int pageSize, String name, String province, String level, String type);
}
