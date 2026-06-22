package org.example.springboot.interceptor;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class Login implements HandlerInterceptor {
    @Autowired
    private StringRedisTemplate redisTemplate;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception{
        //请求头中获取token
        String token = request.getHeader("token");
        //判断token是否为空，redis中是否存了token
        if(token == null||!redisTemplate.hasKey("token:"+token)){
            //状态码401
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            //响应内容类型为JSON
            response.setContentType("application/json;charset=utf-8");
            //响应体写入错误信息
            response.getWriter().write("{\"code\":500,\"msg\":\"未登录\"}");
            return false;
        }
        return true;
    }
}
