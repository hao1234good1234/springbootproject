package com.happy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/user/test1")
    public void test1()
    {
        System.out.println("user-test1");
    }
    @GetMapping("/user/test2")
    public void test2()
    {
        System.out.println("user-test2");
    }

}
