package com.itheima.interceptor;

import com.aliyuncs.utils.StringUtils;
import com.itheima.utils.JwtsUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/*  拦截器  */
@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        log.info("preHandle");
        //1.获取请求路径
        String url = request.getRequestURL().toString();
        //2.判断是否包含login
        if (url.contains("login")) {
            log.info("登录请求，放行");
            //目标资源方法执行前执行。 返回true：放行    返回false：不放行
            return true;
        }
        //3.获取请求头中的令牌（token）
        String jwt = request.getHeader("token");
        //4.判断令牌是否存在
        if (StringUtils.isEmpty(jwt)){
            log.info("请求头中不存在token，返回401");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return false;
        }
        //5.校验令牌
        try {
            JwtsUtils.parseJWT(jwt);
        } catch (Exception e) {
            e.printStackTrace();
            log.info("令牌校验失败，返回401");
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return false;
        }
        //6.放行
        log.info("令牌校验通过，放行");
        return true;
    }

}
