package com.happy.configuration;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
public class DatabaseConfig {
    @Value("${jdbc.username}")
    private String db_username;
    @Value("${jdbc.password}")
    private String db_password;
}
