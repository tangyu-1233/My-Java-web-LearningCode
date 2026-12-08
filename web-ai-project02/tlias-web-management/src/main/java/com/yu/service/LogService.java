package com.yu.service;

import com.yu.pojo.Log;
import com.yu.pojo.PageResult;
import org.springframework.stereotype.Service;

import java.util.List;

public interface LogService {

    // 分页查询日志
    PageResult<Log> page(Integer page, Integer pageSize);
}
