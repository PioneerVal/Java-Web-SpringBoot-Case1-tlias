package com.springweb.tlias.service;

import com.springweb.tlias.pojo.Emp;
import com.springweb.tlias.pojo.Item;

import java.util.List;

public interface EmpService {

    //查询所有员工信息
    Item getList(Integer page, Integer pageSize);
}
