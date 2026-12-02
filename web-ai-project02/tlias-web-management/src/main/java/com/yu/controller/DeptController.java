package com.yu.controller;


import com.yu.pojo.Dept;
import com.yu.pojo.Result;
import com.yu.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public Result list(){
        System.out.println("查询全部部门数据");
        List<Dept> deptList =  deptService.findAll();
        return Result.success(deptList);
    }

    /*
    * 根据id删除某个部门数据
    * */
    @DeleteMapping("/depts")
    public Result delete(Integer id){
        System.out.println("根据id删除部门：" +  id);
        deptService.deleteById(id);
        return Result.success();
    }
}
