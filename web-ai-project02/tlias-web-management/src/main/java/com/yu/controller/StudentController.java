package com.yu.controller;

import com.yu.pojo.PageResult;
import com.yu.pojo.Result;
import com.yu.pojo.Student;
import com.yu.pojo.StudentQueryParam;
import com.yu.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/students")
@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    /*
    * 分页查询学生信息
    * */
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("分页查询学生信息: {}", studentQueryParam);
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }
}
