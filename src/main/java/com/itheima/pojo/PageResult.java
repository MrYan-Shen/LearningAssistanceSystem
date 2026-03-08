package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
/*
* 封装结果实体类
* */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {
    //这两个变量名不是乱写的，而是开发文档就是这样规定的
    private Long total;
    private List<T> rows;

}
