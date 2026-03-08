package com.itheima.controller;


import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Options;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    /**
     * @RequestParam 设置默认值
     * 形参过多时，使用对象进行封装，减少参数的个数
     */
    @GetMapping
    public Result page(EmpQueryParam  param) {
        log.info("分页查询，参数：{}", param);
        PageResult pageResult = empService.page(param);
        return Result.success(pageResult);
    }

    //Options 获取主键
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("保存员工，数据：{}", emp);
        empService.insert(emp);
        return Result.success();
    }

    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("批量删除员工，ids：{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /**
     * * 2.6 查询全部员工
     * */
    @GetMapping("/list")
    public Result empList(){
        log.info("查询全部员工");
        List<Emp> list = empService.list();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id) {
        log.info("查询员工，id：{}", id);
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("更新员工，数据：{}", emp);
        empService.updateById(emp);
        return Result.success();
    }
}
