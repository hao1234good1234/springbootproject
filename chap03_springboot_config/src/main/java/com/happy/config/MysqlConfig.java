package com.happy.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MysqlConfig {
    @Value("${app.mysql.datasource.username}")
    private String datasourceUsername;
    @Value("${app.mysql.datasource.password}")
    private String datasourcePassword;

    public String getMysqlInfo(){
        return "mysql username:" + datasourceUsername + " mysql password:" + datasourcePassword;
    }
}
