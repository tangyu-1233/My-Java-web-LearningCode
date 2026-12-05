package com.yu.service.impl;


import com.yu.mapper.EmpMapper;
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
}
