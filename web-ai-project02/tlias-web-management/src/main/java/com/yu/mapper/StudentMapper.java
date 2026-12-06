package com.yu.mapper;

import com.yu.pojo.Student;
import com.yu.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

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

    /*
    * 违纪处理
    * */
    @Update("update student set violation_count = #{violationCount}, violation_score = #{violationScore}, " +
            "update_time = #{updateTime} where id = #{id}")
    void violation(Student stu);

    /*
    * 统计学生学历
    * */
    List<Map<String, Object>> countStudentDegreeData();

    /*
    * 统计学生人数
    * */
    List<Map<String, Object>> countStudentCountData();
}
