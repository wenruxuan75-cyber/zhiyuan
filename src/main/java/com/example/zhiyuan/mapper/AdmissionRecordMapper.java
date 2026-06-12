package com.example.zhiyuan.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.zhiyuan.entity.AdmissionRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface AdmissionRecordMapper extends BaseMapper<AdmissionRecord> {

    IPage<AdmissionRecord> selectPageWithDetail(Page<AdmissionRecord> page,
                                                 @Param("collegeId") Long collegeId,
                                                 @Param("majorId") Long majorId,
                                                 @Param("year") Integer year);

    List<AdmissionRecord> selectListWithDetail();
}
