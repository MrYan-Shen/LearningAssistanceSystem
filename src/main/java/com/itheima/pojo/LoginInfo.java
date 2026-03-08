package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 登录成功结果封装类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginInfo {
    private Integer id; //员工ID
    private String username; //用户名
    private String name; //姓名
    /*
    token:
    * 校验用户的登录状态,token校验存在且合法就放行,token校验不存在或者不合法就说明没登录或者篡改token了,
    *    给前端返回错误信息(401状态码),前端接收到401状态码就跳转登录页面,重新登录.
    * */
    private String token; //令牌
}

