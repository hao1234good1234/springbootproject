package com.happy.domain;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
public class MyApp {
    @Value("${myapp.username}")
    private String username;
    @Value("${myapp.age}")
    private int age;
    @Value("${myapp.email}")
    private String email;
    @Value("${myapp.gender}")
    private boolean gender;
}
