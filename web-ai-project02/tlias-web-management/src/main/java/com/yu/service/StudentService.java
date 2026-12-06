package com.yu.service;

import com.yu.pojo.PageResult;
import com.yu.pojo.Student;
import com.yu.pojo.StudentQueryParam;

public interface StudentService {

    /*
    * 分页查询学生信息
    * */
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    /*
    * 添加学生
    * */
    void add(Student student);

    /*
    * 根据id查询学生信息
    * */
    Student getById(Integer id);

    /*
    * 修改学生信息
    * */
    void update(Student student);

    /*
    * 删除学生信息
    * */
    void delete(Integer id);

    /*
    * 违纪处理
    * */
    void violation(Integer id, Integer score);
}
