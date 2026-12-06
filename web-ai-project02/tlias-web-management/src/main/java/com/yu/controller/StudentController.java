package com.yu.controller;

import com.yu.pojo.PageResult;
import com.yu.pojo.Result;
import com.yu.pojo.Student;
import com.yu.pojo.StudentQueryParam;
import com.yu.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    /*
    * 添加学员
    * */
    @PostMapping
    public Result add(@RequestBody Student student){
        log.info("添加学员: {}", student);
        studentService.add(student);
        return Result.success();
    }

    /*
    * 根据id查询学员信息
    * */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){
        log.info("根据id查询学员信息: {}", id);
        Student student = studentService.getById(id);
        return Result.success(student);
    }

    /*
    * 修改学生信息
    * */
    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("修改学生信息: {}", student);
        studentService.update(student);
        return Result.success();
    }

    /*
    * 删除学生信息
    * */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除学生信息: {}", id);
        studentService.delete(id);
        return Result.success();
    }

    /*
    * 违纪处理
    * */
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score){
        log.info("违纪处理: {}", id);
        studentService.violation(id, score);
        return Result.success();
    }
}
