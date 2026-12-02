package com.yu;

import com.yu.mapper.UserMapper;
import com.yu.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class SpringbootMybatisQuickstartApplicationTests {

    @Autowired
    private UserMapper userMapper;
    
    @Test
    public void testFindAll(){
        List<User> userList = userMapper.findAll();
        userList.forEach(System.out::println);
    }

    /*
    * 测试删除
    * */
    @Test
    public void testDelete(){
        userMapper.deleteById(5);
    }

    /*
    * 测试新增
    * */
    @Test
    public void testInsert(){
        User user = new User(null,"yu","123456","钰",18);
        userMapper.insert(user);
    }

    /*
    * 测试更新
    * */
    @Test
    public void testUpdate(){
        User user = new User(6,"qudandan","123456","瞿丹丹",20);
        userMapper.update(user);
    }


    /*
    * 测试根据用户名和密码查询用户信息
    * */
    @Test
    public void testFindByUsernameAndPassword(){
        User user = userMapper.findByUsernameAndPassword("qudandan", "123456");
        System.out.println(user);
    }
}
