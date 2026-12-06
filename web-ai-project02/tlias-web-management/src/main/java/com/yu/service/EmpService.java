package com.yu.service;

import com.yu.pojo.Emp;
import com.yu.pojo.EmpQueryParam;
import com.yu.pojo.LoginInfo;
import com.yu.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {

    /*
    * 分页查询员工
    * page: 当前页
    * pageSize: 每页查询数
    * */
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    /*
    * 添加员工
    * */
     void save(Emp emp);


     /*
     * 删除员工
     * */
    void delete(List<Integer> ids);


    /*
    * 根据id查询员工
    * */
    Emp getInfo(Integer id);

    /*
    * 修改员工
    * */
    void update(Emp emp);

    /*
    * 查询所有员工
    * */
    List<Emp> findAll();

    /*
    * 员工登录
    * */
    LoginInfo login(Emp emp);
}
