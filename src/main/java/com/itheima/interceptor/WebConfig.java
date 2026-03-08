package com.itheima.interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/* 配置拦截器 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private TokenInterceptor tokenInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册自定义拦截器对象，并设置拦截路径
        registry.addInterceptor(tokenInterceptor)
                .addPathPatterns("/**") //例如：/emp/**：拦截所有/emp下的请求, /emp/*:拦截所有/emp下的请求，但只拦截一个；
                .excludePathPatterns("/login");//设置不拦截的请求路径;
    }
}
