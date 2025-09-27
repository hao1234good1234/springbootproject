package com.happy.config;

import com.happy.domain.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * 根据激活的环境，创建不同的bean
 */
@Configuration
public class UserConfiguration {
    @Bean
    @Profile("prod")
    public User user1() {
        return new User(1, "生产");
    }

    @Bean
    @Profile("test")
    public User user2() {
        return new User(1, "测试");
    }

    @Bean
    @Profile("dev")
    public User user3() {
        return new User(1, "开发");
    }

}
