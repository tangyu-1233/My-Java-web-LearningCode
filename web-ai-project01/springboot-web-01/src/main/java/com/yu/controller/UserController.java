package com.yu.controller;

import com.yu.pojo.User;
import com.yu.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileNotFoundException;
import java.util.List;

/**
 * 用户信息Controller
 **/
@RestController
public class UserController {

    @Autowired
    private UserService userService;
    @RequestMapping("/list")
    public List<User> list() throws FileNotFoundException {
        //1.调用Service获取数据
        List<User> userList = userService.findAll();
        //2.返回数据，Spring 会自动把 List<User> 序列化为 JSON 数组
        return userList;
    }

}
