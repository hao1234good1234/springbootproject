package com.happy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:database.properties")
public class Chap02SpringbootAnnotationApplication {

    public static void main(String[] args) {
        SpringApplication.run(Chap02SpringbootAnnotationApplication.class, args);
    }

}
