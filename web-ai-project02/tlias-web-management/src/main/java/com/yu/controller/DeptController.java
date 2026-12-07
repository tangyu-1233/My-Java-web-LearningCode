package com.yu.controller;


import com.yu.anno.LogOperation;
import com.yu.pojo.Dept;
import com.yu.pojo.Result;
import com.yu.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
* 部门管理Controller
* */
@Slf4j //日志
@RequestMapping("/depts")
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    //@RequestMapping(value = "/depts",method = RequestMethod.GET)//method:指定请求方式
    /*
     * 查询全部部门数据
     * */
    @GetMapping
    public Result list() {
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    /*
     * 根据id删除某个部门数据
     * */
    @LogOperation
    @DeleteMapping
    public Result delete(Integer id) {
        //System.out.println("根据id删除部门：" + id);
        log.info("根据id删除部门:{}", id);
        deptService.deleteById(id);
        return Result.success();
    }

    /*
     * 添加部门数据
     * */
    @LogOperation
    @PostMapping
    public Result add(@RequestBody Dept dept) {//RequestBody:将请求体中的json数据转换为java对象
        //System.out.println("添加部门：" + dept);
        log.info("添加部门:{}", dept);
        deptService.add(dept);
        return Result.success();
    }

    /*
     * 根据id查询某个部门数据
     * */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {//PathVariable:将路径中的id绑定到参数上
        //System.out.println("根据id查询部门：" + id);
        log.info("根据id查询部门:{}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    /*
     * 修改部门数据
     * */
    @LogOperation
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        //System.out.println("修改部门：" + dept);
        log.info("修改部门:{}", dept);
        deptService.update(dept);
        return Result.success();

    }
}
