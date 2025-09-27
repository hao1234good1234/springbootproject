package com.happy.service.impl;

import com.happy.service.UserService;
import org.springframework.stereotype.Service;

@Service("userService")
public class UserServiceImpl implements UserService {
    @Override
    public void addUser() {
        System.out.println("添加用户");
    }

    @Override
    public void deleteUser(int id) {
        System.out.println("删除用户");
    }
}
