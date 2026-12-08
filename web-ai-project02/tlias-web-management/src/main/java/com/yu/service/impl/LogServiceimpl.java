package com.yu.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.yu.mapper.LogMapper;
import com.yu.pojo.Log;
import com.yu.pojo.PageResult;
import com.yu.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service                                  // 关键：必须是 Spring Bean
public class LogServiceimpl implements LogService {

    @Autowired
    private LogMapper logMapper;

    @Override
    public PageResult<Log> page(Integer page, Integer pageSize) {
        //1.分页参数兜底(前端不传时给默认值)
        if (page == null || page < 1) {
            page = 1;
        }
        if (pageSize == null || pageSize < 1) {
            pageSize = 10;
        }

        //2.开启分页(只对紧接着的第一条查询生效)
        PageHelper.startPage(page, pageSize);

        //3.查询
        List<Log> list = logMapper.list();
        Page<Log> p = (Page<Log>) list;

        //4.封装 total + rows
        return new PageResult<>(p.getTotal(), p.getResult());
    }
}
