package com.example.zhiyuan.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.zhiyuan.entity.UserVolunteer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserVolunteerMapper extends BaseMapper<UserVolunteer> {

    List<UserVolunteer> selectByUserIdWithDetail(@Param("userId") Long userId);
}
