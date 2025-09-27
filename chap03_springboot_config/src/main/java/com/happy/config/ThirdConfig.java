package com.happy.config;

import com.happy.domain.ThirdClass;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ThirdConfig {
    @Bean
    @ConfigurationProperties("third")
    public ThirdClass thirdClass(){
        return new ThirdClass();
    }
}
