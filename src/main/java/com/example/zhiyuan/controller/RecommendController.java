package com.example.zhiyuan.controller;

import com.example.zhiyuan.entity.UserVolunteer;
import com.example.zhiyuan.service.SysUserService;
import com.example.zhiyuan.service.UserVolunteerService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@Controller
@RequestMapping("/recommend")
public class RecommendController {

    @Resource
    private UserVolunteerService volunteerService;

    @Resource
    private SysUserService sysUserService;

    @GetMapping("/index")
    public String index(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        com.example.zhiyuan.entity.SysUser user = sysUserService.findByUsername(userDetails.getUsername());
        model.addAttribute("user", user);
        return "recommend/index";
    }

    @GetMapping("/result")
    public String recommend(@AuthenticationPrincipal UserDetails userDetails,
                            @RequestParam(required = false) Integer rushRatio,
                            @RequestParam(required = false) Integer stableRatio,
                            @RequestParam(required = false) Integer guaranteeRatio,
                            Model model) {
        try {
            com.example.zhiyuan.entity.SysUser user = sysUserService.findByUsername(userDetails.getUsername());
            List<UserVolunteer> recommendations = volunteerService.recommendVolunteers(
                    user.getId(), rushRatio, stableRatio, guaranteeRatio);
            model.addAttribute("recommendations", recommendations);
            model.addAttribute("user", user);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "recommend/result";
    }

    @GetMapping("/custom")
    public String customPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        com.example.zhiyuan.entity.SysUser user = sysUserService.findByUsername(userDetails.getUsername());
        model.addAttribute("user", user);
        return "recommend/custom";
    }
}
