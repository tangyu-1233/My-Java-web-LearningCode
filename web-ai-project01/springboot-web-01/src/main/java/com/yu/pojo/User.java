package com.yu.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//用户信息
//lombok 注解
@Data //提供 getter 和 setter 方法，以及 toString()、equals() 和 hashCode() 方法
@AllArgsConstructor //提供全参构造方法
@NoArgsConstructor //提供无参构造方法
public class User {

    private Integer id;
    private String username;
    private String password;
    private String name;
    private Integer age;
    private LocalDateTime updateTime;

}
