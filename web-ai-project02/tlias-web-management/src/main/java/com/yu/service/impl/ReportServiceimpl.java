package com.yu.service.impl;


import com.yu.mapper.EmpMapper;
import com.yu.mapper.StudentMapper;
import com.yu.pojo.ClazzCountOption;
import com.yu.pojo.JobOption;
import com.yu.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Service
public class ReportServiceimpl implements ReportService {


    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public JobOption getEmpJobData() {
        //调用Mapper层的countEmpJobData方法，获取职位数据
        List<Map<String, Object>> list = empMapper.countEmpJobData();

        //组装数据，返回
        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("total")).toList();

        return new JobOption(jobList, dataList);

    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenderData();
    }

    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        return studentMapper.countStudentDegreeData();
    }

    @Override
    public ClazzCountOption getStudentCountData() {
        //1.查询每个班级的人数(班级名称 + 人数)
        List<Map<String, Object>> list = studentMapper.countStudentCountData();

        //2.拆成两个数组(顺序一一对应)
        List<Object> clazzList = list.stream().map(map -> map.get("cname")).toList();
        List<Object> dataList = list.stream().map(map -> map.get("scount")).toList();

        //3.组装返回
        return new ClazzCountOption(clazzList, dataList);
    }
}
