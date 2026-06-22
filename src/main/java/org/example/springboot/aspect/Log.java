package org.example.springboot.aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Aspect
@Component
public class Log {
    private static final Logger log = LoggerFactory.getLogger(Log.class);

    //拦截Service方法
    @Around("execution(* org.example.springboot.service.impl.*.*(..))")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        String classname = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();

        try{
            Object result = joinPoint.proceed();
            long costTime = System.currentTimeMillis() - startTime;
            log.info("{} {} 成功，耗时 {}ms",classname,methodName,costTime);
            return result;
        }catch(Exception e){
            long costTime = System.currentTimeMillis() - startTime;
            log.error("{} {} 失败，耗时 {}ms，异常{}",classname,methodName,costTime,e.getMessage());
            throw e;
        }
    }
}
