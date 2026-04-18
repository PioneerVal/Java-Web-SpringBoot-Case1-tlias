package com.springweb.tlias.service;

import com.springweb.tlias.pojo.PageBean;

import java.time.LocalDateTime;

public interface EmpService {

    //查询所有员工信息
    PageBean getList(Integer page, Integer pageSize, String name, Short gender, LocalDateTime begin,LocalDateTime end);
}
