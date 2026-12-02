package com.yu.service;

import com.yu.pojo.Emp;
import com.yu.pojo.PageResult;

public interface EmpService {

    /*
    * 分页查询员工
    * page: 当前页
    * pageSize: 每页查询数
    * */
    PageResult<Emp> page(Integer page, Integer pageSize);
}
