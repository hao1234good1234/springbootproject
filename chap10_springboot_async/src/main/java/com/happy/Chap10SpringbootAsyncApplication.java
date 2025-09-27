package com.happy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class Chap10SpringbootAsyncApplication {

    public static void main(String[] args) {
        SpringApplication.run(Chap10SpringbootAsyncApplication.class, args);
    }

}
