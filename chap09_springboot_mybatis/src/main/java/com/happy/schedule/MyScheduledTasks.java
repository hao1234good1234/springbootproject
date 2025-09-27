package com.happy.schedule;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class MyScheduledTasks {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    @Async
    @Scheduled(fixedRate = 5000) // 每隔5秒执行一次
    public void scheduledTask() {
        System.out.println("定时任务开始执行：" + LocalDateTime.now().format(FORMATTER));
    }

}
