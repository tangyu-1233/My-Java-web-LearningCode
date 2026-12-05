package com.yu.service;

import com.yu.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {

    /**
     * 统计各个职位人数
     */
    JobOption getEmpJobData();

    /**
     * 统计各个性别人数
     */
    List<Map<String, Object>> getEmpGenderData();
}
