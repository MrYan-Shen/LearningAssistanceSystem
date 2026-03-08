package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;

import java.util.List;

public interface ClazzService {

    PageResult page(ClazzQueryParam empQueryParam);

    void insert(Clazz clazz);

    void delete(Integer id);

    Clazz findById(Integer id);

    void updateById(Clazz clazz);

    List<Clazz> list();
}
