package com.yu.mapper;

import com.yu.pojo.Emp;
import com.yu.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/*
 * 员工信息
 * */
@Mapper
public interface EmpMapper {

    //--------------------------原始分页查询实现------------------------
    /*
     * 查询总记录数
     * */
    //@Select("select count(*) from emp e left join dept d on e.dept_id = d.id")
    //public Long count();


    /*
     * 分页查询
     * */
    //@Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id " +
    //        "order by update_time desc limit #{start} , #{pageSize}")
    //public List<Emp> list(Integer start, Integer pageSize);

    /**
     * 查询所有的员工及其对应的部门名称
     */
    //@Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id order by update_time desc")
    public List<Emp> list(EmpQueryParam empQueryParam);

    /**
     * 添加员工
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")// 返回自增主键
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "VALUES(#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime}) ")
    public int insert(Emp emp);

    /*
    * 根据id批量删除员工基本信息
    * */
    public void deleteByIds(List<Integer> ids);

    /**
     * 根据id查询员工信息
     */
    Emp getById(Integer id);

    /**
     * 根据id更新员工信息
     */
    void updateById(Emp emp);

    /*
    * 统计员工信息
    * */
    public List<Map<String , Object>> countEmpJobData();

    /*
    * 统计各个性别人数
    * */
    public List<Map<String , Object>> countEmpGenderData();

    /**
     * 查询所有员工信息
     */
    @Select("select * from emp")
    List<Emp> findAll();

    /**
     * 根据用户名和密码登录
     */
    @Select("select id,name,username from emp where username = #{username} and password = #{password}")
    Emp getByUsernameAndPassword(Emp emp);
}
