package com.happy.aspect;

import com.happy.annotation.Tx;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.*;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class StudentAspect {

//    @Before(value = "@annotation(tx)")
    public void before(Tx tx) {
        String value = tx.value();
        System.out.println("value = " + value);
        System.out.println("===自定义前置增强===");
    }

//    @After(value = "@annotation(com.happy.annotation.Tx)")
    public void after() {
        System.out.println("===自定义后置增强===");
    }

//    @Around(value = "@annotation(tx)")
    public Object around(ProceedingJoinPoint joinPoint, Tx tx) {
        String value = tx.value();
        System.out.println("value = " + value);
        System.out.println("===自定义环绕增强===");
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
            // 执行目标方法
            proceed = joinPoint.proceed();
        } catch (Throwable e) {
            e.printStackTrace();
        }
        return proceed;

    }

    @AfterThrowing(value = "@annotation(com.happy.annotation.Tx)", throwing = "e")
    public void exp(Exception e) {
        System.out.println("===自定义异常增强===");
        System.out.println("异常：" + e.getMessage());
    }
}
