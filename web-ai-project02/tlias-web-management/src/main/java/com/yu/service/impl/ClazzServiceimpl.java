package com.yu.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.yu.mapper.ClazzMapper;
import com.yu.pojo.Clazz;
import com.yu.pojo.ClazzQueryParam;
import com.yu.pojo.PageResult;
import com.yu.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceimpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;
    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        //设置分页参数
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());

        //执行查询
        List<Clazz> clazzList = clazzMapper.list(clazzQueryParam);
        Page<Clazz> p = (Page<Clazz>)clazzList;

        //计算班级状态
        LocalDate now = LocalDate.now();
        p.getResult().forEach(clazz -> {
            if(clazz.getEndDate() != null && clazz.getEndDate().isBefore(now) ){
                clazz.setStatus("已结课");
            }else if(clazz.getBeginDate() != null && clazz.getBeginDate().isAfter(now) ){
                clazz.setStatus("未开班");
            }else{
                clazz.setStatus("在读中");
            }
        });

        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Override
    public void delete(Integer id) {
       //获取班级人数
       int count =  clazzMapper.countStudentsByClazzId(id);

       //若班级人数大于0，则不允许删除
        if(count > 0 ){
            throw new RuntimeException("班级人数大于0，不允许删除");
        }
        clazzMapper.delete(id);
    }

    @Override
    public void add(Clazz clazz) {
        //补全创建时间和更新时间
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.add(clazz);
    }

    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.getById(id);
    }

    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }

    @Override
    public List<Clazz> findAll() {
        return clazzMapper.findAll();
    }
}
