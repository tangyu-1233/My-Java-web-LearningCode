package com.yu.controller;

import com.yu.pojo.Log;
import com.yu.pojo.PageResult;
import com.yu.pojo.Result;
import com.yu.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/log")                 // 路径前缀必须用 @RequestMapping
public class LogController {

    @Autowired
    private LogService logService;

    @GetMapping("/page")
    public Result page(Integer page, Integer pageSize) {
        log.info("分页查询操作日志: page={}, pageSize={}", page, pageSize);
        PageResult<Log> pageResult = logService.page(page, pageSize);
        return Result.success(pageResult);
    }
}
