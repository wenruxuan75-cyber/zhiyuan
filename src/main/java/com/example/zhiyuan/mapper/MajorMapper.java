package com.example.zhiyuan.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.zhiyuan.entity.Major;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface MajorMapper extends BaseMapper<Major> {

    IPage<Major> selectPageWithCollege(Page<Major> page,
                                        @Param("name") String name,
                                        @Param("collegeId") Long collegeId,
                                        @Param("subjectType") String subjectType);
}
