package com.yu.controller;

import com.yu.pojo.ClazzCountOption;
import com.yu.pojo.JobOption;
import com.yu.pojo.Result;
import com.yu.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;

    /*
    * 统计各个职位人数
    * */
    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    /*
    * 统计员工性别
    * */
    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        List<Map<String, Object>> genderData = reportService.getEmpGenderData();
        return Result.success(genderData);
    }

    /*
    * 统计学员学历
    * */
    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        List<Map<String, Object>> degreeData = reportService.getStudentDegreeData();
        return Result.success(degreeData);
    }

    /*
    * 统计班级人数
    * */
    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        ClazzCountOption studentCountData = reportService.getStudentCountData();
        return Result.success(studentCountData);
    }

}
