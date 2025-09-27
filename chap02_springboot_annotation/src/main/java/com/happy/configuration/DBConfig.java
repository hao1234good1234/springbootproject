package com.happy.configuration;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

//@Component
@ConfigurationProperties("db")
@Data
public class DBConfig {
    private String username;
    private String password;
}
