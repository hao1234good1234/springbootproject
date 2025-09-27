package com.config;

import com.happy.domain.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class MyConfiguration {
    @Primary
    @Bean
    public User user1(){
        return new User("lihao", 18);
    }

    @Bean
    public User user2(){
        return new User("mintai", 18);
    }
}