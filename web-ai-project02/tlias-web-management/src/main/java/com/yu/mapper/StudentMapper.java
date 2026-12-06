package com.yu.mapper;

import com.yu.pojo.Student;
import com.yu.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface StudentMapper {

    /*
    * 分页查询学生信息
    * */
    List<Student> list(StudentQueryParam studentQueryParam);
    /*
    * 添加学生
    * */
    void insert(Student student);

    /*
    * 根据id查询学生信息(修改时回表查询)
    * */
    @Select("SELECT * FROM student WHERE id = #{id}")
    Student getById(Integer id);

    /*
    * 修改学生信息
    * */
    void update(Student student);
    /*
    * 根据id删除学生信息
    * */
    @Delete("DELETE FROM student WHERE id = #{id}")
    void delete(Integer id);
}
