package com.example.zhiyuan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.zhiyuan.entity.College;
import com.example.zhiyuan.mapper.CollegeMapper;
import com.example.zhiyuan.service.CollegeService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class CollegeServiceImpl extends ServiceImpl<CollegeMapper, College> implements CollegeService {

    @Override
    public IPage<College> listByCondition(int pageNum, int pageSize, String name, String province, String level, String type) {
        LambdaQueryWrapper<College> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(name)) {
            wrapper.like(College::getName, name);
        }
        if (StringUtils.hasText(province)) {
            wrapper.eq(College::getProvince, province);
        }
        if (StringUtils.hasText(level)) {
            wrapper.eq(College::getLevel, level);
        }
        if (StringUtils.hasText(type)) {
            wrapper.eq(College::getType, type);
        }
        wrapper.orderByAsc(College::getName);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
