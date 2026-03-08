package com.itheima.utils;

public class CurrentHolder {

    private static final ThreadLocal<Integer> CURRENT_LOCAL = new ThreadLocal<>();


    public static void setCurrentId(Integer employeeId) {
        /* 设置当前线程的线程局部变量的值 */
        CURRENT_LOCAL.set(employeeId);
    }


    public static Integer getCurrentId() {
        /* 返回当前线程所对应的线程局部变量的值 */
        return CURRENT_LOCAL.get();
    }


    public static void remove() {
        /* 移除当前线程的线程局部变量 */
        CURRENT_LOCAL.remove();
    }
}