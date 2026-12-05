package com.yu.mapper;

import com.yu.pojo.Student;
import com.yu.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentMapper {

    /*
    * 分页查询学生信息
    * */
    List<Student> list(StudentQueryParam studentQueryParam);
}
