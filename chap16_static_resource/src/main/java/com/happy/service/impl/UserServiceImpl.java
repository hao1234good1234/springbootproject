package com.happy.service.impl;

import com.happy.entity.User;
import com.happy.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public User getUser() {
        return new User("happy", 18);
    }
}
