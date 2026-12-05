package com.yu.controller;

import com.yu.pojo.Emp;
import com.yu.pojo.EmpQueryParam;
import com.yu.pojo.PageResult;
import com.yu.pojo.Result;
import com.yu.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/*
* 员工管理Controller
* */
@RequestMapping("/emps")
@Slf4j
@RestController
public class EmpController {
    @Autowired
    private EmpService empService;

    /*
    * 分页查询所有员工
    * */
    @GetMapping
    public Result page(EmpQueryParam empQueryParam){//每页大小默认值为10
        log.info("查询部门：{}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    /*
    * 添加员工
    * */
    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("保存员工：{}", emp);
        empService.save(emp);
        return Result.success();
    }

    /*
    * 删除员工
    * */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("删除员工：{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /*
    * 根据id查询员工
    * */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){//PathVariable:将路径中的id绑定到参数上
        log.info("根据id查询员工:{}", id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    /*
    * 修改员工
    * */
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工：{}", emp);
        empService.update(emp);
        return Result.success();
    }

    /*
    * 查询所有员工
    * */
    @GetMapping("/list")
    public Result findAll(){
        log.info("查询所有员工");
        List<Emp> empList = empService.findAll();
        return Result.success(empList);

    }
}
