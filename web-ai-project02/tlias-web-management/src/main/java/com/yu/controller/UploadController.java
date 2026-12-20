package com.yu.controller;

import com.yu.pojo.Result;
import com.yu.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    /*
    * 上传文件(本地磁盘存储方案)
    * */
    /*@PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("name:{}, age:{}, file:{}", name, age, file);
        //获取原始文件名
        String originalFilename = file.getOriginalFilename();

        //Uuid, 避免文件名重复,生成新的文件名
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFilename = UUID.randomUUID().toString() + extension;

        //保存文件
        file.transferTo(new File("D:/images/" + newFilename));

        return Result.success();
    }*/

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("前端传递过来的文件:{}", file.getOriginalFilename());
        String URL = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        //将文件交给OSS存储管理.getOriginalFilename());
        log.info("上传文件的URL:{}", URL);

        return Result.success(URL);
    }
}
