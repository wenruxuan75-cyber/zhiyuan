package com.example.zhiyuan.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.zhiyuan.entity.SysUser;

public interface SysUserService extends IService<SysUser> {

    SysUser findByUsername(String username);

    void register(SysUser user);

    void updateUserInfo(SysUser user);

    IPage<SysUser> listStudents(int pageNum, int pageSize);

    void resetPassword(Long userId);

    void updateUserStatus(Long userId, Integer status);
}
