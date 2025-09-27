package com.happy;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Chap01SpringbootHelloApplication {

    public static void main(String[] args) {
//        SpringApplication.run(Chap01SpringbootHelloApplication.class, args);
        // 以上是下面代码的简化形式
        SpringApplication springApplication = new SpringApplication(Chap01SpringbootHelloApplication.class);
        // 关闭banner，需要在开启SpringApplication之前设置
        springApplication.setBannerMode(Banner.Mode.OFF);
        springApplication.run(args);
    }



}
