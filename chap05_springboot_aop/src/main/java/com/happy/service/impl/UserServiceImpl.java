package com.happy.service.impl;

import com.happy.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public Integer addUser() {
        int i = 1 / 0;
        System.out.println("添加用户");
        return 1;
    }

    @Override
    public Integer updateUser() {
        System.out.println("更新用户");
        return 1;
    }
}
