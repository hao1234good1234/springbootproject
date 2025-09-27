package com.happy.configuration;

import com.config.MyConfiguration;
import com.happy.domain.User;
import org.springframework.context.annotation.*;

@Configuration
//@ComponentScan("com.config")
//后者使用下面的方式
@Import(MyConfiguration.class)
public class UserConfiguration {
 /*   @Primary
    @Bean
    public User user1(){
        return new User("haohao", 18);
    }

    @Bean
    public User user2(){
        return new User("nini", 18);
    }*/
}
