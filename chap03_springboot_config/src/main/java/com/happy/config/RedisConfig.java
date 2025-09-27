package com.happy.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedisConfig {
    @Value("${app.redis.host}")
    private String redisHost;
    @Value("${app.redis.port:6739}")
    private int redisPort;

    public String getRedisInfo() {
        return "redisHost：" + redisHost + "，redisPort：" + redisPort;
    }
}
