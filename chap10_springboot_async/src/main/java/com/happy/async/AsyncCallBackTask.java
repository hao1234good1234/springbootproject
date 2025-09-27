package com.happy.async;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
public class AsyncCallBackTask {
    @Async("taskExecutor")
    public CompletableFuture<String> task1(){
        try {
            long startTime = System.currentTimeMillis();
            Thread.sleep(1000);
            long endTime = System.currentTimeMillis();
            System.out.println("当前线程是："+Thread.currentThread().getName()+" task1耗时" + (endTime - startTime)+"毫秒");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return CompletableFuture.completedFuture("task1异步方法执行完");

    }
    @Async("taskExecutor")
    public CompletableFuture<String>  task2(){
        try {
            long startTime = System.currentTimeMillis();
            Thread.sleep(2000);
            long endTime = System.currentTimeMillis();
            System.out.println("当前线程是："+Thread.currentThread().getName()+" task2耗时" + (endTime - startTime)+"毫秒");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return CompletableFuture.completedFuture("task2异步方法执行完");
    }
    @Async("taskExecutor")
    public CompletableFuture<String>  task3(){
        try {
            long startTime = System.currentTimeMillis();
            Thread.sleep(3000);
            long endTime = System.currentTimeMillis();
            System.out.println("当前线程是："+Thread.currentThread().getName()+" task3耗时" + (endTime - startTime)+"毫秒");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return CompletableFuture.completedFuture("task3异步方法执行完");
    }
}
