package com.itheima.service;

import com.itheima.pojo.Dept;

import java.util.List;

public interface DeptService {
    /**
     * 查询全部信息
     */
    List<Dept> findAll();

    /**
     * 根据id删除部门
     */
    void deleteById(int id);

    void insert(Dept dept);

    void update(Dept dept);

    Dept findById(int id);
}
