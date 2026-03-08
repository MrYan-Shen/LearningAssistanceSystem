package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.EmpExprMapper;
import com.itheima.mapper.EmpMapper;
import com.itheima.pojo.*;
import com.itheima.service.EmpLogService;
import com.itheima.service.EmpService;
import com.itheima.utils.JwtsUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;

    /*
    * 分页查询+条件查询
    * */
    @Override
    public PageResult<Emp> page(EmpQueryParam  param) {
        //1.设置分页参数
        PageHelper.startPage(param.getPage(),param.getPageSize());
        //2.执行查询
        List<Emp> list = empMapper.list(param);
        Page<Emp> pageResult = (Page<Emp>) list;
        //3.封装PageResult并返回
        return new PageResult<>(pageResult.getTotal(),pageResult.getResult());
    }

    /*
    * 默认情况下，只有出现RuntimeException(运行时异常)才会回滚事务
    * 通过rollbackFor这个属性可以指定出现何种异常类型回滚事务
    * */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void insert(Emp emp) {
        try {
            //补全信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());

            empMapper.insert(emp);

            Integer id = emp.getId();
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)){
                exprList.forEach(expr -> {
                    expr.setEmpId(id);
                });
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            //记录操作日志
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), emp.toString());
            empLogService.insertLog(empLog);
        }
    }

    @Transactional
    @Override
    public void delete(List<Integer> ids) {
        empMapper.deleteByIds(ids);

        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getById(Integer id) {
        return empMapper.getById(id);
    }

    @Override
    public void updateById(Emp emp) {
        //补全信息
        emp.setUpdateTime(LocalDateTime.now());

        empMapper.updateById(emp);
        //删除老的经历
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));

        //添加新的经历
        Integer empId = emp.getId();
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            exprList.forEach(empExpr -> empExpr.setEmpId(empId));
            empExprMapper.insertBatch(exprList);
        }
    }

    @Override
    public List<Emp> list() {
        //1. 查询所有员工信息
        List<Emp> allEmpList = empMapper.allEmpList();
        //2. 解析查询结果，封装返回对象
        return allEmpList;
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp empLogin = empMapper.getUsernameAndPassword(emp);
        if(empLogin != null){
            //1. 生成JWT令牌
            Map<String,Object> dataMap = new HashMap<>();
            dataMap.put("id", empLogin.getId());
            dataMap.put("username", empLogin.getUsername());

            String jwt = JwtsUtils.generateJwt(dataMap);
            LoginInfo loginInfo = new LoginInfo(empLogin.getId(), empLogin.getUsername(), empLogin.getName(), jwt);
            return loginInfo;
        }
        return null;
    }

    @Override
    public PageResult<Emp> page(Integer page, Integer pageSize) {
        //1.设置分页参数
        PageHelper.startPage(page,pageSize);
        //2.执行查询
        List<Emp> list = empMapper.findAll();
        Page<Emp> pageResult = (Page<Emp>) list;
        //3.封装PageResult并返回
        return new PageResult<>(pageResult.getTotal(),pageResult.getResult());

    }

}
