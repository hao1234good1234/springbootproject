package com.happy.aspect;

import com.fasterxml.jackson.databind.jsontype.impl.SimpleNameIdResolver;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.SourceLocation;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class UserAspect {
    //    public static final String POINTCUT_USER = "execution(* com.happy.service.impl.UserServiceImpl.*(..))";
    public static final String POINTCUT_USER = "execution(* com.happy.service.impl.UserServiceImpl.*(..))";

//    @Before(value = POINTCUT_USER)
    public void before() {
        System.out.println("===前置增强===");
    }

//    @After(value = POINTCUT_USER)
    public void after() {
        System.out.println("===后置增强===");
    }

    @Around(value = POINTCUT_USER)
    public Object around(ProceedingJoinPoint joinPoint) {
        before();
        Object proceed = null;
        try {
            Object[] args = joinPoint.getArgs();
            System.out.println("入参："+Arrays.toString(args));
            Signature signature = joinPoint.getSignature();
            Class declaringType = signature.getDeclaringType();
            System.out.println("目标类的类型："+declaringType);
            String name = signature.getName();
            System.out.println("方法名：" + name);
            String declaringTypeName = signature.getDeclaringTypeName();
            System.out.println("全类名：" + declaringTypeName);
            Object target = joinPoint.getTarget();
            System.out.println("目标类："+target);
            // 执行目标方法
            proceed = joinPoint.proceed();
        } catch (Throwable e) {
            e.printStackTrace();
        }
        after();
        return proceed;

    }

//    @AfterThrowing(value = POINTCUT_USER, throwing = "e")
    public void exp(Exception e) {
        System.out.println("异常：" + e.getMessage());
    }
}
