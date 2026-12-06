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
}
