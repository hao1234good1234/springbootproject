package com.happy.config;

import org.apache.juli.logging.LogFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.config.CronTask;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;

import java.util.Date;

@Configuration
@EnableScheduling
public class DynamicSchedulingConfig implements SchedulingConfigurer {
    Logger logger = LoggerFactory.getLogger(DynamicSchedulingConfig.class);

    @Value("${dynamic.task.cron}")
    private String cronExpression;

    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        taskRegistrar.setScheduler(taskScheduler());

        // 动态注册任务
        Runnable task = () -> {
            System.out.println("动态任务执行: " + new Date());
            String name = Thread.currentThread().getName();
            logger.info("线程："+name+"动态任务执行: " + new Date());};

        CronTask cronTask = new CronTask(task, cronExpression);
        taskRegistrar.addCronTask(cronTask);
    }

    @Bean
    public TaskScheduler taskScheduler() {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        scheduler.setPoolSize(5);                    // 线程池大小
        scheduler.setThreadNamePrefix("scheduled-task-"); // 线程名前缀
        scheduler.setAwaitTerminationSeconds(60);    // 关闭时等待时间
        scheduler.setWaitForTasksToCompleteOnShutdown(true); // 等待任务完成
        return scheduler;
    }
}


