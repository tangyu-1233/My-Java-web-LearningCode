package com.yu.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.yu.mapper.StudentMapper;
import com.yu.pojo.PageResult;
import com.yu.pojo.Student;
import com.yu.pojo.StudentQueryParam;
import com.yu.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceimpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;
    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {
        //设置分页参数
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());

        //执行查询
        List<Student> studentList = studentMapper.list(studentQueryParam);
        Page<Student> p = (Page<Student>) studentList;

        //封装结果
        return new PageResult<>(p.getTotal(), p.getResult());
    }

    @Override
    public void add(Student student) {
        //时间处理
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        //执行添加
        studentMapper.insert(student);
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void update(Student student) {
        //时间处理
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    @Override
    public void delete(Integer id) {
        studentMapper.delete(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void violation(Integer id, Integer score) {
        //1.校验参数
        if (score == null || score <= 0) {
            throw new RuntimeException("违纪分数要大于0");
        }
        //2.查询学员原信息(拿到原有违纪次数、扣分)
        Student old = studentMapper.getById(id);
        if (old == null) {
            throw new RuntimeException("该学员不存在");
        }
        //3.判空兜底:null 按 0 处理，避免拆箱 NPE：包装类 → 基本数据类型要做非空处理
        int oldScore = old.getViolationScore() == null ? 0 : old.getViolationScore();
        int oldCount = old.getViolationCount() == null ? 0 : old.getViolationCount();

        //4.在原值基础上累加
        Student stu = new Student();
        stu.setId(id);                                       //关键:把前端传来的 id 带上
        stu.setViolationScore((short) (oldScore + score));   //int 结果 → 强转回 short
        stu.setViolationCount((short) (oldCount + 1));
        stu.setUpdateTime(LocalDateTime.now());

        //5.更新
        studentMapper.violation(stu);
    }


}
