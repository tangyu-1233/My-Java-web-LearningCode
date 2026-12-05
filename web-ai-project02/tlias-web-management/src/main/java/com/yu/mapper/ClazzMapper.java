package com.yu.mapper;

import com.yu.pojo.Clazz;
import com.yu.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {
    /**
     * 根据查询条件分页查询
     */
    public List<Clazz> list(ClazzQueryParam clazzQueryParam);
}
