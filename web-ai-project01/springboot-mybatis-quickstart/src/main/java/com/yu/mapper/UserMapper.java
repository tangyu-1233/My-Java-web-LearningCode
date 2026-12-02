package com.yu.mapper;

import com.yu.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    /*
    * 查询所有用户
    * */
   // @Select("select id, username, password, name, age from user")
    public List<User> findAll();

    /*
    * 根据id删除用户
    * */
    @Delete("delete from user where id = #{id}")
    public void deleteById(Integer id);


    /*
    * 新增用户
    * */
    @Insert("insert into user(username, password, name, age) values(#{username}, #{password}, #{name}, #{age})")
    public void insert(User user);

    /*
    * 更新用户
    * */
    @Update("update user set username = #{username}, password = #{password}, name = #{name}, age = #{age} where id = #{id}")
    public void update(User user);


    /*
    * 根据用户名和密码查询用户信息
    * */
    @Select("select * from user where username = #{username} and password = #{password} ")
    public User findByUsernameAndPassword(@Param("username") String username, @Param("password") String password);
}
