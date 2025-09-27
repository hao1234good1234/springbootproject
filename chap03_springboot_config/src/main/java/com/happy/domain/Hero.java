package com.happy.domain;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 将配置绑定到简单的bean中：
 * 首先必须的注解是
 *
 * @ConfigurationProperties("hero") 使绑定生效的注解有四种方式：
 * 第一种. 需要绑定的bean上加注解@Component + @ConfigurationProperties("hero")
 * 第二种、需要绑定的bean上加注解@Congiguration + @ConfigurationProperties("hero")
 * 第三种、需要在启动类上加注解@EnableConfigurationProperties(Hero.class)
 * 第四种、需要在启动类上加注解@ConfigurationPropertiesScan(basePackages = "com.happy.domain")
 */
//@Component //第一种方式
//@Configuration //第二种方式
@Data
@ConfigurationProperties("hero")
public class Hero {
    // 绑定基本数据类型
    private Integer id;
    private Integer age;
    private String name;
    private Date birth;
    private String[] hobby;
    // 绑定list、set、map集合
    private List<String> list;
    private Set<String> set;
    private Map<String, String> map;
    // 绑定对象
    private User user;
    // 绑定对象集合
    private List<User> userList;
    // 绑定对象集合
    private Map<String, User> userMap;
}
