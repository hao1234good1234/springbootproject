package com.happy.controller;

import com.happy.domain.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/index")
public class SimpleController {
    @GetMapping("/simple")
    @ResponseBody  // 返回json数据
    public User getUser(){
        return new User("happy", 18);
    }
}
