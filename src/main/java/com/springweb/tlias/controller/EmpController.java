package com.springweb.tlias.controller;

import com.springweb.tlias.pojo.Result;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmpController {

    @RequestMapping("/deptList")
    public Result list(){
        return Result.success("请求成功！");
    }
}
