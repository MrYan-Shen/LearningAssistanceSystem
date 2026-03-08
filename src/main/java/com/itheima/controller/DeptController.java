package com.itheima.controller;

import com.itheima.pojo.Dept;
import com.itheima.pojo.Result;
import com.itheima.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result list(){
        log.info("查询全部数据");
        List<Dept> list = deptService.findAll();
        return Result.success(list);
    }

    @DeleteMapping
    public Result delete(@RequestParam("id") Integer id){
        log.info("根据id删除数据，id为：" + id);
        deptService.deleteById(id);
        return Result.success();
    }

    @PostMapping
    public Result add(@RequestBody Dept dept){
        log.info("添加数据，dept为：" + dept);
        deptService.insert(dept);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result findById(@PathVariable("id") Integer id){
        log.info("查询id为：" + id + "的数据");
        Dept dept = deptService.findById(id);
        return Result.success(dept);
    }

    @PutMapping
    public Result update(@RequestBody Dept dept){
        log.info("修改数据，dept为：" + dept);
        deptService.update(dept);
        return Result.success();
    }
}
