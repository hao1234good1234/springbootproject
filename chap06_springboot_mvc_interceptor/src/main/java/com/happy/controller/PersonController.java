package com.happy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PersonController {
    @GetMapping("/person/test1")
    public void test1(){
        System.out.println("person-test1");
    }
    @GetMapping("/person/test2")
    public void test2(){
        System.out.println("person-test2");
    }
}
