package com.yu.mapper;

import com.yu.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    /*
     * 查询所有部门数据
     * */
    @Select("select id,name,create_time,update_time from dept order by update_time desc")
    List<Dept> findAll();

    /*
     * 根据id删除某个部门数据
     * */
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    /*
     * 添加部门数据
     * */
    @Insert("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    void add(Dept dept);

    /*
     * 根据id查询某个部门数据
     * */
    @Select("select id,name,create_time,update_time from dept where id = #{id}")
    Dept getById(Integer id);

    /*
     * 修改部门数据
     * */
    @Update("update dept set name = #{name},update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);

    /*
     * 根据id查询某个部门下的员工数量
     * */
    @Select("select count(*) from emp where dept_id = #{id}")
    Integer getCountById(Integer id);
}
