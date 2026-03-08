package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ClazzMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.ClazzService;
import com.itheima.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private EmpMapper empMapper;

    @Override
    public PageResult<Clazz> page(ClazzQueryParam param) {
        //1.设置分页参数
        PageHelper.startPage(param.getPage(),param.getPageSize());
        //2.执行查询
        List<Clazz> list = clazzMapper.list(param);
        Page<Clazz> pageResult = (Page<Clazz>) list;
        //3.封装PageResult并返回
        return new PageResult<>(pageResult.getTotal(),pageResult.getResult());
    }

    @Override
    public void insert(Clazz clazz) {
        //补全信息
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());

        clazzMapper.insert(clazz);
    }

    @Override
    public void delete(Integer id) {
        clazzMapper.deleteById(id);
    }

    @Override
    public Clazz findById(Integer id) {
        Clazz clazz = clazzMapper.findById(id);
        //获取班主任
        Emp emp = empMapper.getById(clazz.getMasterId());
        clazz.setMasterName(emp.getName());
        return clazz;
    }

    @Override
    public void updateById(Clazz clazz) {
        Clazz clazz1 = findById(clazz.getId());
        clazz.setUpdateTime(LocalDateTime.now());
        clazz.setMasterName(clazz1.getMasterName());
        clazzMapper.updateById(clazz);
    }

    @Override
    public List<Clazz> list() {
        return  clazzMapper.findAll();

    }
}
