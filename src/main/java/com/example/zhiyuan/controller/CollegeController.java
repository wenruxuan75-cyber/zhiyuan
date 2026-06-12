package com.example.zhiyuan.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.zhiyuan.entity.College;
import com.example.zhiyuan.entity.Major;
import com.example.zhiyuan.service.CollegeService;
import com.example.zhiyuan.service.MajorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Controller
@RequestMapping("/college")
public class CollegeController {

    @Resource
    private CollegeService collegeService;

    @Resource
    private MajorService majorService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "10") int pageSize,
                       @RequestParam(required = false) String name,
                       @RequestParam(required = false) String province,
                       @RequestParam(required = false) String level,
                       @RequestParam(required = false) String type,
                       Model model) {
        IPage<College> page = collegeService.listByCondition(pageNum, pageSize, name, province, level, type);
        model.addAttribute("page", page);
        model.addAttribute("name", name);
        model.addAttribute("province", province);
        model.addAttribute("level", level);
        model.addAttribute("type", type);
        return "college/list";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        College college = collegeService.getById(id);
        model.addAttribute("college", college);
        // 查询该院校下的专业
        IPage<Major> majorPage = majorService.listByCondition(1, 50, null, id, null);
        model.addAttribute("majors", majorPage.getRecords());
        return "college/detail";
    }
}
