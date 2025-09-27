package com.happy;

import com.happy.Service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Chap14LombokApplicationTests {
    @Autowired
    private UserServiceImpl userService;
    @Test
    void contextLoads() {
        userService.addUser();
    }

}
