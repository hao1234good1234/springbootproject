package com.happy.configuration;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(DBConfig.class)
public class DBAutoConfig {
    private DBConfig dbConfig;
    public DBAutoConfig(DBConfig dbConfig) {
        this.dbConfig = dbConfig;
    }
    public DBConfig getDBConfig() {
        return dbConfig;
    }
}
