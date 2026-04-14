package com.springweb.tlias.controller;

import com.springweb.tlias.pojo.Dept;
import com.springweb.tlias.pojo.Result;
import com.springweb.tlias.service.DeptService;
import com.springweb.tlias.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j

@RestController
public class DeptController {

    //注入service层对象
    @Autowired
    DeptService deptService;


    /*请求路径：/depts
    请求方式：GET
    接口描述：该接口用于部门列表数据查询
    */
    @GetMapping("/depts")
    public Result list(){

        log.info("查询全部部门信息");
        //调用service层查询部门信息
      List<Dept> listDept =  deptService.list();

        return Result.success(listDept);
    }

    /*
    * 请求路径：/depts/{id}
    请求方式：DELETE
    接口描述：该接口用于根据ID删除部门数据*/
    @DeleteMapping("/depts/{id}")
    public Result deleteDept(@PathVariable Integer id){
        deptService.deleteDeptById(id);
        return Result.success();
    }

    /**
     *
     * @param dept
     * @return
     */
    @PostMapping("/depts")
    public Result addDept(@RequestBody Dept dept){

        log.info("添加部门信息，名字是：{}",dept);

        //调用service层添加部门信息
        deptService.addDept(dept);
        return Result.success();
    }

    @GetMapping("/depts/{id}")
    public Result listById(@PathVariable Integer id){

        log.info("根据id查询部门信息，id为{}",id);
        //调用service查询部门信息
        Dept dept = new Dept();
       dept = deptService.listById(id);

        return Result.success(dept);
    }

    @PutMapping("/depts")
    public Result updateDept(@RequestBody Dept dept){
        log.info("根据修改部门信息-id：{}，新部门名字：{}",dept.getId(),dept.getName());
        deptService.updateDept(dept);
        return Result.success();
    }

}
