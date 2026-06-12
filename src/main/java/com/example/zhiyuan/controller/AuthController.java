package com.example.zhiyuan.controller;

import com.example.zhiyuan.entity.SysUser;
import com.example.zhiyuan.service.SysUserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Controller
public class AuthController {

    @Resource
    private SysUserService sysUserService;

    @GetMapping("/login")
    public String loginPage(@RequestParam(value = "error", required = false) String error,
                            @RequestParam(value = "logout", required = false) String logout,
                            Model model) {
        if (error != null) {
            model.addAttribute("error", "用户名或密码错误");
        }
        if (logout != null) {
            model.addAttribute("msg", "已成功退出登录");
        }
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(SysUser user, Model model) {
        try {
            SysUser existing = sysUserService.findByUsername(user.getUsername());
            if (existing != null) {
                model.addAttribute("error", "用户名已存在");
                return "register";
            }
            sysUserService.register(user);
            model.addAttribute("msg", "注册成功，请登录");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "注册失败：" + e.getMessage());
            return "register";
        }
    }

    @GetMapping("/user/info")
    public String userInfoPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        SysUser user = sysUserService.findByUsername(userDetails.getUsername());
        model.addAttribute("user", user);
        return "user/info";
    }

    @PostMapping("/user/info")
    public String updateUserInfo(SysUser user, @AuthenticationPrincipal UserDetails userDetails, Model model) {
        try {
            SysUser currentUser = sysUserService.findByUsername(userDetails.getUsername());
            user.setId(currentUser.getId());
            user.setUsername(currentUser.getUsername());
            user.setPassword(currentUser.getPassword());
            user.setRole(currentUser.getRole());
            sysUserService.updateUserInfo(user);
            model.addAttribute("user", user);
            model.addAttribute("msg", "信息更新成功");
        } catch (Exception e) {
            model.addAttribute("error", "更新失败：" + e.getMessage());
        }
        return "user/info";
    }
}
