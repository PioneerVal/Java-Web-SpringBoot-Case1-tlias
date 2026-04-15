package com.springweb.tlias.controller;


import com.springweb.tlias.pojo.Item;
import com.springweb.tlias.pojo.Result;
import com.springweb.tlias.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
public class EmpController{

    //注入service层对象，使用接口多态
    @Autowired
    EmpService empService;
    @GetMapping("/emps")
    public Result list(Integer page,Integer pageSize){
        log.info("查询所有部门信息，分页返回，起始位置为：{},每也展示：{}条数据",page,pageSize);

        //调用service层方法
       Item item = empService.getList(page,pageSize);

        return Result.success(item);
    }

}