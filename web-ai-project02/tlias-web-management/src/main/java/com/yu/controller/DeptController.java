package com.yu.controller;


import com.yu.pojo.Dept;
import com.yu.pojo.Result;
import com.yu.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    //@RequestMapping(value = "/depts",method = RequestMethod.GET)//method:指定请求方式
    /*
     * 查询全部部门数据
     * */
    @GetMapping("/depts")
    public Result list() {
        System.out.println("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    /*
     * 根据id删除某个部门数据
     * */
    @DeleteMapping("/depts")
    public Result delete(Integer id) {
        System.out.println("根据id删除部门：" + id);
        deptService.deleteById(id);
        return Result.success();
    }

    /*
     * 添加部门数据
     * */
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept) {
        System.out.println("添加部门：" + dept);
        deptService.add(dept);
        return Result.success();
    }

    /*
     * 根据id查询某个部门数据
     * */
    @GetMapping("/depts/{id}")
    public Result getInfo(@PathVariable Integer id) {
        System.out.println("根据id查询部门：" + id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    /*
     * 修改部门数据
     * */
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept) {
        System.out.println("修改部门：" + dept);
        deptService.update(dept);
        return Result.success();

    }
}
