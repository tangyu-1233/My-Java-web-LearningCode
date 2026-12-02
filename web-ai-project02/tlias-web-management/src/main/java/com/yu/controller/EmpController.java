package com.yu.controller;

import com.yu.pojo.Emp;
import com.yu.pojo.PageResult;
import com.yu.pojo.Result;
import com.yu.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/*
* 员工管理Controller
* */
@RequestMapping("/emps")
@Slf4j
@RestController
public class EmpController {
    @Autowired
    private EmpService empService;
    @GetMapping
    public Result page(@RequestParam(defaultValue = "1") Integer page, //当前页默认值为1
                       @RequestParam(defaultValue = "10") Integer pageSize){//每页大小默认值为10
        log.info("page: {}, pageSize: {}", page, pageSize);
        PageResult<Emp> pageResult = empService.page(page,pageSize);
        return Result.success(pageResult);
    }
}
