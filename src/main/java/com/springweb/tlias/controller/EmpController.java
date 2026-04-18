package com.springweb.tlias.controller;


import com.springweb.tlias.pojo.PageBean;
import com.springweb.tlias.pojo.Result;
import com.springweb.tlias.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@Slf4j
@RestController
public class EmpController{

    //注入service层对象，使用接口多态
    @Autowired
    EmpService empService;
    @GetMapping("/emps")
    public Result list(@RequestParam(defaultValue = "1") Integer page,   //若未传参数，则设置默认值为1
                       @RequestParam(defaultValue = "5") Integer pageSize,
                       String name,
                       Short gender,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDateTime begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDateTime end
                       ){

        log.info("查询所有部门信息，条件为：name={},gender={},开始时间={},结束时间={},显示第几页={},每页显示的数量={}",name,gender,begin,end,page,pageSize);

        //调用service层方法
       PageBean item = empService.getList(page,pageSize,name,gender,begin,end);

        return Result.success(item);
    }

}