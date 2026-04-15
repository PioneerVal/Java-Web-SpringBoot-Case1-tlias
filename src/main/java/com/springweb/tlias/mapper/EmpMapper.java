package com.springweb.tlias.mapper;

import com.springweb.tlias.pojo.Emp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmpMapper {

    //分页查询员工信息
    @Select("select * from emp limit #{start},#{size}")
    List<Emp> selectAllEmps(Integer start,Integer size);

    //查询所有员工的总数
    @Select("select count(*) from emp")
    long selectAllEmpsTotal();
}
