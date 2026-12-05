package com.yu.mapper;

import com.yu.pojo.Clazz;
import com.yu.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ClazzMapper {
    /**
     * 根据查询条件分页查询
     */
    public List<Clazz> list(ClazzQueryParam clazzQueryParam);

    /*
    * 根据班级id查询学生人数
    * */
    @Select("select count(*) from student where clazz_id = #{id}")
    int countStudentsByClazzId(Integer id);

    /**
     * 根据id删除班级
     */
    @Delete("delete from clazz where id = #{id}")
    void delete(Integer id);

    /**
     * 新增班级
     */
    @Insert("insert into clazz (name, room, begin_date, end_date, master_id, subject, create_time, update_time) " +
            "values (#{name}, #{room}, #{beginDate}, #{endDate}, #{masterId}, #{subject}, #{createTime}, #{updateTime})")
    void add(Clazz clazz);

    /**
     * 根据id查询班级
     */
    @Select("select * from clazz where id = #{id}")
    Clazz getById(Integer id);

    /**
     * 更新班级
     */
    void update(Clazz clazz);

    /**
     * 查询所有班级
     */
    @Select("select * from clazz")
    List<Clazz> findAll();
}
