package com.happy;

import com.happy.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Chap12AopAnnotionApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(Chap12AopAnnotionApplication.class, args);
        UserService userService = applicationContext.getBean("userService", UserService.class);
        userService.addUser();
        userService.deleteUser(190);
    }

}
