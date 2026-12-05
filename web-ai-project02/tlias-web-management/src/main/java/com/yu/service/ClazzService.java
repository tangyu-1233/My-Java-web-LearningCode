package com.yu.service;


import com.yu.pojo.Clazz;
import com.yu.pojo.ClazzQueryParam;
import com.yu.pojo.PageResult;

public interface ClazzService {

    /*
    * 分页查询班级
    * */
    PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    /*
    * 新增班级
    * */

    /*
    * 根据id删除班级
    * */
    void delete(Integer id);

    /*
    * 新增班级
    * */
    void add(Clazz clazz);

    /*
    * 根据id查询班级
    * */
    Clazz getById(Integer id);

    /*
    * 修改班级
    * */
    void update(Clazz clazz);
}
