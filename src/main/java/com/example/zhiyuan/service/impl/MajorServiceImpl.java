package com.example.zhiyuan.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.zhiyuan.entity.Major;
import com.example.zhiyuan.mapper.MajorMapper;
import com.example.zhiyuan.service.MajorService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class MajorServiceImpl extends ServiceImpl<MajorMapper, Major> implements MajorService {

    @Resource
    private MajorMapper majorMapper;

    @Override
    public IPage<Major> listByCondition(int pageNum, int pageSize, String name, Long collegeId, String subjectType) {
        return majorMapper.selectPageWithCollege(new Page<>(pageNum, pageSize), name, collegeId, subjectType);
    }
}
