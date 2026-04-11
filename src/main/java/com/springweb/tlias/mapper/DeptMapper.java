package com.springweb.tlias.mapper;

import com.springweb.tlias.pojo.Dept;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DeptMapper {

    //查询部门数据
    @Select("select * from dept")
    List<Dept> deptList();

    @Delete("delete from dept where id = #{id}")
    void deleteDeptById(Integer id);
}
