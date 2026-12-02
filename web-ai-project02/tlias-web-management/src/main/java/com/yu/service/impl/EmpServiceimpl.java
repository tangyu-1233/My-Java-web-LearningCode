package com.yu.service.impl;

import com.yu.mapper.EmpMapper;
import com.yu.pojo.Emp;
import com.yu.pojo.PageResult;
import com.yu.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpServiceimpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {
        //1.调用Mapper接口，查询总记录数
        Long count = empMapper.count();
        //2.调用Mapper接口，查询当前页数据
        Integer start = (page - 1) * pageSize;
        List<Emp> rows = empMapper.list(start, pageSize);

        //3.封装PageResult对象并返回
        return new PageResult<Emp>(count,rows);
    }
}
