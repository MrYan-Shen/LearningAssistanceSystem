package com.itheima.controller;

import com.itheima.pojo.*;
import com.itheima.service.ClazzService;
import com.itheima.utils.LogOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Options;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {
    @Autowired
    private ClazzService clazzService;

    /*
    * 为什么LogOperation添加在了Controller层，而不是Service层？
    * 操作日志通常记录的是“用户执行了某个操作”这一行为，而这个行为的入口是 Controller
    * */
    @LogOperation
    @GetMapping
    public Result page(ClazzQueryParam param) {
        log.info("分页查询，参数：{}", param);
        PageResult pageResult = clazzService.page(param);
        return Result.success(pageResult);
    }

    @LogOperation
    @PostMapping
    public Result insert(@RequestBody Clazz clazz) {
        log.info("添加班级，参数：{}", clazz);
        clazzService.insert(clazz);
        return Result.success();
    }

    @LogOperation
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除班级，参数：{}", id);
        clazzService.delete(id);
        return Result.success();
    }

    @LogOperation
    @PutMapping
    public Result update(@RequestBody Clazz clazz) {
        log.info("修改班级，参数：{}", clazz);
        clazzService.updateById(clazz);
        return Result.success();
    }

    /*
    * 根据id查询班级信息
    * */
    @LogOperation
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id) {
        log.info("查询班级，参数：{}", id);
        Clazz clazz = clazzService.findById(id);
        return Result.success(clazz);
    }

    /*
    * 查询所有班级信息
     */
    @GetMapping("/list")
    public Result list() {
        log.info("查询所有班级");
        return Result.success(clazzService.list());
    }
}
