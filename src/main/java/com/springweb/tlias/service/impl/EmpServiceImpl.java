package com.springweb.tlias.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.springweb.tlias.mapper.EmpMapper;
import com.springweb.tlias.pojo.Emp;
import com.springweb.tlias.pojo.PageBean;
import com.springweb.tlias.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    EmpMapper empMapper;

    @Override
    public PageBean getList(Integer page, Integer pageSize, String name, Short gender, LocalDateTime begin, LocalDateTime end) {

       /* //计算起始位置
        int start = (page - 1) * pageSize;
        //分页查询员工信息
        List<Emp> emps = empMapper.selectAllEmps(start, pageSize);
        //查询所有员工的总数
        long total = empMapper.selectAllEmpsTotal();*/

        //设置分页参数
        PageHelper.startPage(page,pageSize);

        //执行查询
        List<Emp> empList = empMapper.selectEmps(name,gender,begin,end);

        //获取结果,使用PageHelper提供的Page,只需要将集合强转即可
        Page<Emp> p = (Page<Emp>) empList;
        System.out.println(p.getTotal());
        System.out.println(p.getResult());

        //封装数据
        return new PageBean(p.getTotal(),p.getResult());



    }
}
