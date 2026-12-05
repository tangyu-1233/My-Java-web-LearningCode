package com.yu.service;


import com.yu.pojo.Clazz;
import com.yu.pojo.ClazzQueryParam;
import com.yu.pojo.PageResult;

public interface ClazzService {

    /*
    * 分页查询班级
    * */
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);
}
