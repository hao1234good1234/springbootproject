package com.happy.controller;

import com.happy.async.AsyncCallBackTask;
import com.happy.async.AsyncTask;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/async")
public class AsyncController {
    @Autowired
    private AsyncTask asyncTask;
    @Autowired
    private AsyncCallBackTask asyncCallBackTask;

    @RequestMapping("/doAsync")
    public Map<String, Object> doAsync() {
        Map<String, Object> hashMap = new HashMap<>();
        long startTime = System.currentTimeMillis();
        asyncTask.task1();
        asyncTask.task2();
        asyncTask.task3();
        long endTime = System.currentTimeMillis();
        hashMap.put("code", 200);
        hashMap.put("message", "耗时" + (endTime - startTime) + "毫秒");
        return hashMap;
    }

    @RequestMapping("/doAsync1")
    public Map<String, Object> doAsync1() {
        Map<String, Object> hashMap = new HashMap<>();
        long startTime = System.currentTimeMillis();

        // ✅ 1. 先并行提交所有任务（不阻塞）
        CompletableFuture<String> task1Future = asyncCallBackTask.task1();
        CompletableFuture<String> task2Future = asyncCallBackTask.task2();
        CompletableFuture<String> task3Future = asyncCallBackTask.task3();

        // ✅ 2. 等待所有任务完成（这才是正确的并行等待）
        CompletableFuture.allOf(task1Future, task2Future, task3Future).join();

        // ✅ 3. 获取结果（此时已完成，不会阻塞）
        try {
            String result1 = task1Future.get();
            String result2 = task2Future.get();
            String result3 = task3Future.get();
            System.out.println("task1 result: " + result1);
            System.out.println("task2 result: " + result2);
            System.out.println("task3 result: " + result3);
        } catch (Exception e) {
            e.printStackTrace();
        }

        long endTime = System.currentTimeMillis();
        hashMap.put("code", 200);
        hashMap.put("message", "耗时" + (endTime - startTime) + "毫秒");
        return hashMap;
    }

}
