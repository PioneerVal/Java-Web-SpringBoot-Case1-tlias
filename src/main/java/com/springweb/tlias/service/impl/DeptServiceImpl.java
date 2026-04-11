package com.springweb.tlias.service.impl;

import com.springweb.tlias.mapper.DeptMapper;
import com.springweb.tlias.pojo.Dept;
import com.springweb.tlias.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

}
