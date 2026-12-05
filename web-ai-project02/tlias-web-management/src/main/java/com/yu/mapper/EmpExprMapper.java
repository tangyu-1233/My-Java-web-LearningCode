package com.yu.mapper;

import com.yu.pojo.EmpExpr;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/*
 * 员工工作经历
 * */
@Mapper
public interface EmpExprMapper {

    /*
     * 批量添加员工经历信息
     * */
    //@Insert("insert into emp_expr(emp_id, begin, end, company, job) VALUES(#{empId}, #{begin}, #{end}, #{company}, #{job})")
    void insertBatch(@Param("exprList") List<EmpExpr> exprList);

    /*
     * 批量删除员工经历信息
     * */
    void deleteByEmpIds(@Param("empIds") List<Integer> empIds);
}
