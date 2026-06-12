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
@RequestMapping("/volunteer")
public class VolunteerController {

    @Resource
    private UserVolunteerService volunteerService;

    @Resource
    private SysUserService sysUserService;

    @GetMapping("/fill")
    public String fillPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        com.example.zhiyuan.entity.SysUser user = sysUserService.findByUsername(userDetails.getUsername());
        List<UserVolunteer> volunteers = volunteerService.listByUserId(user.getId());
        List<String> risks = volunteerService.checkRisk(user.getId());
        model.addAttribute("volunteers", volunteers);
        model.addAttribute("risks", risks);
        model.addAttribute("user", user);
        return "volunteer/fill";
    }

    @PostMapping("/add")
    public String addVolunteerPost(@AuthenticationPrincipal UserDetails userDetails,
                                   @RequestParam Long collegeId,
                                   @RequestParam Long majorId,
                                   @RequestParam(required = false) String volunteerType,
                                   @RequestParam(required = false, defaultValue = "本科") String batch,
                                   Model model) {
        return addVolunteer(userDetails, collegeId, majorId, volunteerType, batch, model);
    }

    @GetMapping("/add")
    public String addVolunteer(@AuthenticationPrincipal UserDetails userDetails,
                               @RequestParam Long collegeId,
                               @RequestParam Long majorId,
                               @RequestParam(required = false) String volunteerType,
                               @RequestParam(required = false, defaultValue = "本科") String batch,
                               Model model) {
        try {
            com.example.zhiyuan.entity.SysUser user = sysUserService.findByUsername(userDetails.getUsername());
            volunteerService.addVolunteer(user.getId(), collegeId, majorId, volunteerType, batch);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "redirect:/volunteer/fill";
    }

    @PostMapping("/remove/{id}")
    public String removeVolunteerPost(@PathVariable Long id,
                                      @AuthenticationPrincipal UserDetails userDetails) {
        return removeVolunteer(id, userDetails);
    }

    @GetMapping("/remove/{id}")
    public String removeVolunteer(@PathVariable Long id,
                                  @AuthenticationPrincipal UserDetails userDetails) {
        try {
            com.example.zhiyuan.entity.SysUser user = sysUserService.findByUsername(userDetails.getUsername());
            volunteerService.removeVolunteer(id, user.getId());
        } catch (Exception e) {
            // 忽略
        }
        return "redirect:/volunteer/fill";
    }

    @PostMapping("/sort")
    public String updateSort(@RequestParam Long id, @RequestParam Integer sortNum,
                             @AuthenticationPrincipal UserDetails userDetails) {
        try {
            com.example.zhiyuan.entity.SysUser user = sysUserService.findByUsername(userDetails.getUsername());
            volunteerService.updateSortNum(id, sortNum, user.getId());
        } catch (Exception e) {
            // 忽略
        }
        return "redirect:/volunteer/fill";
    }

    @PostMapping("/submit")
    public String submitVolunteers(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        try {
            com.example.zhiyuan.entity.SysUser user = sysUserService.findByUsername(userDetails.getUsername());
            volunteerService.submitVolunteers(user.getId());
            model.addAttribute("msg", "志愿提交成功");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "redirect:/volunteer/fill";
    }

    @GetMapping("/export")
    public String exportPage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        com.example.zhiyuan.entity.SysUser user = sysUserService.findByUsername(userDetails.getUsername());
        List<UserVolunteer> volunteers = volunteerService.listByUserId(user.getId());
        model.addAttribute("volunteers", volunteers);
        model.addAttribute("user", user);
        return "volunteer/export";
    }
}
