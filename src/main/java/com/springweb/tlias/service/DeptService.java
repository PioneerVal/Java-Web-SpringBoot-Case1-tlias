package com.springweb.tlias.service;

import com.springweb.tlias.pojo.Dept;

import java.util.List;

public interface DeptService {

    /*
    * 查询部门信息
    * */
    List<Dept> list();


    //根据id删除部门信息
    void deleteDeptById(Integer id);

    //添加部门信息
    void addDept(Dept dept);

    //根据Id查询部门信息
   Dept listById(Integer id);

    void updateDept(Dept dept);

}
