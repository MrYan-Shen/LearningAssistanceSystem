package com.itheima.service;

import com.itheima.pojo.ClazzQueryParam;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {

    PageResult page(StudentQueryParam  studentQueryParam);

    void delete(List<Integer> ids);

    void insert(Student student);

    Student findById(Integer id);

    void updateById(Student student);

    void updateViolation(Integer id, Integer score);
}
