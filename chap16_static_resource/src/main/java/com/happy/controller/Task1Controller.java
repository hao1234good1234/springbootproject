package com.happy.controller;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Task1Controller {

    @GetMapping("/info1/{id}")
    public String getInfo(@PathVariable String id) {
        if ("1".equals(id)) {
            throw new IllegalArgumentException("无效的ID：" + id); 
        }
        return "ID：" + id;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleException(IllegalArgumentException e) {
        return "错误信息111：" + e.getMessage();
    }


}
