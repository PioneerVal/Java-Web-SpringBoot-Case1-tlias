package com.springweb.tlias.service.impl;

import com.springweb.tlias.mapper.EmpMapper;
import com.springweb.tlias.pojo.Emp;
import com.springweb.tlias.pojo.Item;
import com.springweb.tlias.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    EmpMapper empMapper;

    @Override
    public Item getList(Integer page, Integer pageSize) {

        //计算起始位置
        int start = (page - 1) * pageSize;
        //分页查询员工信息
        List<Emp> emps = empMapper.selectAllEmps(start, pageSize);

        //查询所有员工的总数
        long total = empMapper.selectAllEmpsTotal();

        //封装数据
        Item item = new Item();
        item.setTotal(total);
        item.setRows(emps);

        return item;


    }
}
