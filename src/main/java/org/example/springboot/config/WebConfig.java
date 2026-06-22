package org.example.springboot.config;

import org.example.springboot.interceptor.Login;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private Login login;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //注册拦截器
        registry.addInterceptor(login)
                .addPathPatterns("/**")    //拦截所有请求路径
                .excludePathPatterns(
                        "/user/login",
                        "/user/register"
                );
    }

}
