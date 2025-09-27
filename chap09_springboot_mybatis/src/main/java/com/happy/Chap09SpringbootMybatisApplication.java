package com.happy;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@MapperScan("com.happy.mapper")
@EnableScheduling
@EnableAsync  // 启用异步
public class Chap09SpringbootMybatisApplication {

        public static void main(String[] args) {
            SpringApplication.run(Chap09SpringbootMybatisApplication.class, args);
        }

    /**
     * 测试springboot的两大核心之自动配置
     * @param args
     */
/*    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(Chap09SpringbootMybatisApplication.class, args);
        Object sqlSessionFactory = applicationContext.getBean("sqlSessionFactory");
        System.out.println("sqlSessionFactory = " + sqlSessionFactory);
        Object transactionManager = applicationContext.getBean("transactionManager");
        System.out.println("transactionManager = " + transactionManager);
        applicationContext.close();
    }*/


}
