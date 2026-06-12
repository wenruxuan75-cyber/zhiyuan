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
import java.util.List;

@Controller
@RequestMapping("/major")
public class MajorController {

    @Resource
    private MajorService majorService;

    @Resource
    private CollegeService collegeService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "10") int pageSize,
                       @RequestParam(required = false) String name,
                       @RequestParam(required = false) Long collegeId,
                       @RequestParam(required = false) String subjectType,
                       Model model) {
        try {
            IPage<Major> page = majorService.listByCondition(pageNum, pageSize, name, collegeId, subjectType);
            List<College> colleges = collegeService.list();
            model.addAttribute("page", page);
            model.addAttribute("colleges", colleges);
            model.addAttribute("name", name);
            model.addAttribute("collegeId", collegeId);
            model.addAttribute("subjectType", subjectType);
            System.out.println("=== DEBUG: page.records.size=" + page.getRecords().size()
                + ", pages=" + page.getPages() + ", current=" + page.getCurrent());
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", e.getMessage());
        }
        return "major/list";
    }

    @GetMapping("/debug")
    @ResponseBody
    public String debug() {
        try {
            IPage<Major> page = majorService.listByCondition(1, 10, null, null, null);
            StringBuilder sb = new StringBuilder();
            sb.append("total=").append(page.getTotal()).append(" pages=").append(page.getPages());
            for (Major m : page.getRecords()) {
                sb.append("<br>").append(m.getName()).append(" | collegeName=").append(m.getCollegeName());
            }
            return sb.toString();
        } catch (Exception e) {
            return "ERROR: " + e.getClass().getName() + " - " + e.getMessage();
        }
    }
}
