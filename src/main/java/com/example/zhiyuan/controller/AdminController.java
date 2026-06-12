package com.example.zhiyuan.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.zhiyuan.entity.*;
import com.example.zhiyuan.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Resource
    private SysUserService sysUserService;

    @Resource
    private CollegeService collegeService;

    @Resource
    private MajorService majorService;

    @Resource
    private AdmissionRecordService admissionRecordService;

    @Resource
    private SysConfigService sysConfigService;

    @GetMapping("/index")
    public String index() {
        return "admin/index";
    }

    // ========= 用户管理 =========
    @GetMapping("/user/list")
    public String userList(@RequestParam(defaultValue = "1") int pageNum,
                           @RequestParam(defaultValue = "10") int pageSize,
                           Model model) {
        IPage<SysUser> page = sysUserService.listStudents(pageNum, pageSize);
        model.addAttribute("page", page);
        return "admin/user/list";
    }

    @PostMapping("/user/resetPwd/{id}")
    public String resetPassword(@PathVariable Long id) {
        sysUserService.resetPassword(id);
        return "redirect:/admin/user/list";
    }

    @PostMapping("/user/toggleStatus/{id}")
    public String toggleStatus(@PathVariable Long id, @RequestParam Integer status) {
        sysUserService.updateUserStatus(id, status);
        return "redirect:/admin/user/list";
    }

    // ========= 院校管理 =========
    @GetMapping("/college/list")
    public String collegeList(@RequestParam(defaultValue = "1") int pageNum,
                              @RequestParam(defaultValue = "10") int pageSize,
                              Model model) {
        IPage<College> page = collegeService.listByCondition(pageNum, pageSize, null, null, null, null);
        model.addAttribute("page", page);
        return "admin/college/list";
    }

    @GetMapping("/college/add")
    public String collegeAddPage(Model model) {
        model.addAttribute("college", new College());
        return "admin/college/form";
    }

    @GetMapping("/college/edit/{id}")
    public String collegeEditPage(@PathVariable Long id, Model model) {
        model.addAttribute("college", collegeService.getById(id));
        return "admin/college/form";
    }

    @PostMapping("/college/save")
    public String collegeSave(College college) {
        collegeService.saveOrUpdate(college);
        return "redirect:/admin/college/list";
    }

    @PostMapping("/college/delete/{id}")
    public String collegeDelete(@PathVariable Long id) {
        collegeService.removeById(id);
        return "redirect:/admin/college/list";
    }

    // ========= 专业管理 =========
    @GetMapping("/major/list")
    public String majorList(@RequestParam(defaultValue = "1") int pageNum,
                            @RequestParam(defaultValue = "10") int pageSize,
                            Model model) {
        IPage<Major> page = majorService.listByCondition(pageNum, pageSize, null, null, null);
        model.addAttribute("page", page);
        model.addAttribute("colleges", collegeService.list());
        return "admin/major/list";
    }

    @GetMapping("/major/add")
    public String majorAddPage(Model model) {
        model.addAttribute("major", new Major());
        model.addAttribute("colleges", collegeService.list());
        return "admin/major/form";
    }

    @GetMapping("/major/edit/{id}")
    public String majorEditPage(@PathVariable Long id, Model model) {
        model.addAttribute("major", majorService.getById(id));
        model.addAttribute("colleges", collegeService.list());
        return "admin/major/form";
    }

    @PostMapping("/major/save")
    public String majorSave(Major major) {
        majorService.saveOrUpdate(major);
        return "redirect:/admin/major/list";
    }

    @PostMapping("/major/delete/{id}")
    public String majorDelete(@PathVariable Long id) {
        majorService.removeById(id);
        return "redirect:/admin/major/list";
    }

    // ========= 录取数据管理 =========
    @GetMapping("/admission/list")
    public String admissionList(@RequestParam(defaultValue = "1") int pageNum,
                                @RequestParam(defaultValue = "10") int pageSize,
                                Model model) {
        IPage<AdmissionRecord> page = admissionRecordService.listByCondition(pageNum, pageSize, null, null, null);
        model.addAttribute("page", page);
        model.addAttribute("colleges", collegeService.list());
        return "admin/admission/list";
    }

    @GetMapping("/admission/add")
    public String admissionAddPage(Model model) {
        model.addAttribute("admission", new AdmissionRecord());
        model.addAttribute("colleges", collegeService.list());
        model.addAttribute("majors", majorService.list());
        return "admin/admission/form";
    }

    @GetMapping("/admission/edit/{id}")
    public String admissionEditPage(@PathVariable Long id, Model model) {
        model.addAttribute("admission", admissionRecordService.getById(id));
        model.addAttribute("colleges", collegeService.list());
        model.addAttribute("majors", majorService.list());
        return "admin/admission/form";
    }

    @PostMapping("/admission/save")
    public String admissionSave(AdmissionRecord record) {
        admissionRecordService.saveOrUpdate(record);
        return "redirect:/admin/admission/list";
    }

    @PostMapping("/admission/delete/{id}")
    public String admissionDelete(@PathVariable Long id) {
        admissionRecordService.removeById(id);
        return "redirect:/admin/admission/list";
    }

    // ========= Excel导入 =========
    @PostMapping("/college/import")
    public String importCollege(@RequestParam("file") MultipartFile file, Model model) {
        try {
            // TODO: 使用POI实现Excel批量导入
            model.addAttribute("msg", "导入成功");
        } catch (Exception e) {
            model.addAttribute("error", "导入失败：" + e.getMessage());
        }
        return "redirect:/admin/college/list";
    }

    // ========= 系统配置 =========
    @GetMapping("/config")
    public String configPage(Model model) {
        model.addAttribute("configs", sysConfigService.list());
        return "admin/config";
    }

    @PostMapping("/config/update")
    public String configUpdate(@RequestParam String key, @RequestParam String value) {
        sysConfigService.updateConfig(key, value);
        return "redirect:/admin/config";
    }
}
