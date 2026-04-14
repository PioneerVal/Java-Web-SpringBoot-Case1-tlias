package com.springweb.tlias.mapper;

import com.springweb.tlias.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

    //查询部门数据
    @Select("select * from dept")
    List<Dept> deptList();


    //根据Id删除部门
    @Delete("delete from dept where id = #{id}")
    void deleteDeptById(Integer id);

    //新增部门，使用Dept实体类添加添加
    @Insert("insert into dept (name, create_time, update_time) value(#{name},#{createTime},#{updateTime})")
    void insertDeptByName(Dept dept);

    //根据id查询部门信息，封装到实体类中并返回
    @Select("select * from dept where id = #{id}")
    Dept selectById(Integer id);

    @Update("update dept set name = #{name} ,dept.update_time = #{updateTime} where id = #{id} ")
    void updateById(Dept dept);
}
