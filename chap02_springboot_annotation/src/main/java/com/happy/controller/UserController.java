package com.happy.controller;

import com.happy.domain.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @PostMapping("/add")
    public String addUser(@RequestBody User user){
        return "add success";
    }
    @PutMapping("/update")
    public String updateUser(@RequestBody User user){
        return "update success";
    }
    @DeleteMapping("/delete")
    public String deleteUser(@RequestParam("id") int id){
        return "delete success";
    }
    @GetMapping("/users/{userId}")
    public User getUser1(@PathVariable("userId") int id){
        return new User("happy", 18);
    }
    @GetMapping("/users")
    public User getUser2(@RequestParam("id") int id){
        return new User("lisi", 26);
    }
}
