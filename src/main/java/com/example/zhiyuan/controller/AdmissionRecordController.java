package com.example.zhiyuan.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.zhiyuan.entity.AdmissionRecord;
import com.example.zhiyuan.service.AdmissionRecordService;
import com.example.zhiyuan.service.CollegeService;
import com.example.zhiyuan.service.MajorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Controller
@RequestMapping("/admission")
public class AdmissionRecordController {

    @Resource
    private AdmissionRecordService admissionRecordService;

    @Resource
    private CollegeService collegeService;

    @Resource
    private MajorService majorService;

    @GetMapping("/data")
    public String data(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "10") int pageSize,
                       @RequestParam(required = false) Long collegeId,
                       @RequestParam(required = false) Long majorId,
                       @RequestParam(required = false) Integer year,
                       Model model) {
        IPage<AdmissionRecord> page = admissionRecordService.listByCondition(pageNum, pageSize, collegeId, majorId, year);
        model.addAttribute("page", page);
        model.addAttribute("colleges", collegeService.list());
        model.addAttribute("majors", majorService.list());
        model.addAttribute("collegeId", collegeId);
        model.addAttribute("majorId", majorId);
        model.addAttribute("year", year);
        return "admission/data";
    }
}
