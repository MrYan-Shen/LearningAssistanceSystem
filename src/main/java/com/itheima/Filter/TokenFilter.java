package com.itheima.Filter;

import com.itheima.utils.CurrentHolder;
import com.itheima.utils.JwtsUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;
import org.springframework.util.StringUtils;
import java.io.IOException;

/**
 * 令牌校验过滤器
 */
@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter{
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //1.获取请求url
        String url = request.getRequestURL().toString();
        //2.判断请求url是否包含login
        if(url.contains("login")){
            log.info("登录请求，放行");
            filterChain.doFilter(request,response);
            return;
        }
        //3.获取请求头中的令牌(token)
        String jwt = request.getHeader("token");
        //4.判断令牌是否存在，如果不存在，返回错误结果（未登录）
        if(!StringUtils.hasLength(jwt)){
            log.info("请求头中无token，返回错误");
            response.setStatus(HttpStatus.SC_FORBIDDEN);
            return;
        }
        //5. 解析token，如果解析失败，返回错误结果（未登录）。
        try {
            Claims claims = JwtsUtils.parseJWT(jwt);
            Integer empId = (Integer) claims.get("id");
            CurrentHolder.setCurrentId(empId);
            log.info("当前用户id为：{}",empId);
        } catch (Exception e) {
            e.printStackTrace();
            log.info("令牌解析失败");
            response.setStatus(HttpStatus.SC_FORBIDDEN);
            return;
        }
        //6.放行
        log.info("令牌校验通过，合法");
        filterChain.doFilter(request,response);

        //7. 清空当前线程绑定的id
        CurrentHolder.remove();
    }
}
