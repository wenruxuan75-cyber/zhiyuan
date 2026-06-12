package com.example.zhiyuan.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.zhiyuan.entity.SysUser;
import com.example.zhiyuan.mapper.SysUserMapper;
import com.example.zhiyuan.service.SysUserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Resource
    private PasswordEncoder passwordEncoder;

    @Override
    public SysUser findByUsername(String username) {
        return getOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
    }

    @Override
    public void register(SysUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("STUDENT");
        user.setStatus(1);
        save(user);
    }

    @Override
    public void updateUserInfo(SysUser user) {
        updateById(user);
    }

    @Override
    public IPage<SysUser> listStudents(int pageNum, int pageSize) {
        return page(new Page<>(pageNum, pageSize),
                new LambdaQueryWrapper<SysUser>()
                        .eq(SysUser::getRole, "STUDENT")
                        .orderByDesc(SysUser::getCreateTime));
    }

    @Override
    public void resetPassword(Long userId) {
        SysUser user = getById(userId);
        if (user != null) {
            user.setPassword(passwordEncoder.encode("123456"));
            updateById(user);
        }
    }

    @Override
    public void updateUserStatus(Long userId, Integer status) {
        SysUser user = getById(userId);
        if (user != null) {
            user.setStatus(status);
            updateById(user);
        }
    }
}
