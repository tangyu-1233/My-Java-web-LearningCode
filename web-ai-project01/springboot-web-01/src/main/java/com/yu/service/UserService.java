package com.yu.service;

import com.yu.pojo.User;

import java.util.List;

public interface UserService {

    /**
     * 查询所有用户
     */
    public List<User> findAll();
}
