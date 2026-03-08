package com.itheima.utils;

import com.itheima.mapper.OperateLogMapper;
import com.itheima.pojo.OperateLog;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
public class OperationLogAspect {
    @Autowired
    private OperateLogMapper operateLogMapper;

    //环绕通知
    /* @Around("@annotation(log)") 中的 log 不是注解全类名，而是通知方法中参数的 变量名。
        Spring AOP 通过这个变量名将目标方法上的 @LogOperation 注解实例绑定到参数 LogOperation log 上，
        从而可以在通知中访问注解的属性
     */
    @Around("@annotation(log)")
    public Object around(ProceedingJoinPoint joinPoint, LogOperation log) throws Throwable {
        //记录开始时间
        long begin = System.currentTimeMillis();
        //执行目标方法
        Object result = joinPoint.proceed();
        //记录结束时间
        long end = System.currentTimeMillis();
        //耗时
        long costTime = end - begin;

        // 构建日志对象
        OperateLog operateLog = new OperateLog();
        operateLog.setOperateEmpId(getCurrentUserId()); // 需要实现 getCurrentUserId 方法
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setClassName(joinPoint.getTarget().getClass().getName());
        operateLog.setMethodName(joinPoint.getSignature().getName());
        operateLog.setMethodParams(Arrays.toString(joinPoint.getArgs()));
        operateLog.setReturnValue(result.toString());
        operateLog.setCostTime(costTime);

        // 保存日志
        operateLogMapper.insert(operateLog);
        return result;
    }

    /* 示例方法：获取当前用户ID */
    private Integer getCurrentUserId() {
        return CurrentHolder.getCurrentId();
    }
}
