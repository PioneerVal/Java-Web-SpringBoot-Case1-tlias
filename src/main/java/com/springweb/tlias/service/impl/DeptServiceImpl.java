package com.springweb.tlias.service.impl;

import com.springweb.tlias.mapper.DeptMapper;
import com.springweb.tlias.pojo.Dept;
import com.springweb.tlias.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {
    //注入mapper层对象
    @Autowired
   private DeptMapper deptMapper;

    @Override
    public List<Dept> list() {

        //调用持久层查询数据库
        return deptMapper.deptList();
    }

    @Override
    public void deleteDeptById(Integer id) {

        deptMapper.deleteDeptById(id);
    }

    @Override
    public void addDept(Dept dept) {

        //设置其他信息,封装到实体类当中
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());

        //调用Mapper层接口插入数据
        deptMapper.insertDeptByName(dept);
    }

    @Override
    public Dept listById(Integer id) {

        //调用Mapper层接口查询部门信息，并返回
      Dept dept = deptMapper.selectById(id);

      return dept;
    }

    @Override
    public void updateDept(Dept dept) {
        //更新部门中的修改时间
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.updateById(dept);
    }

}
