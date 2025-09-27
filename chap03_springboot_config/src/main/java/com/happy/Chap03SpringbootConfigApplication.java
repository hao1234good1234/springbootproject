package com.happy;

import com.happy.domain.Hero;
import com.happy.domain.ThirdClass;
import org.apache.catalina.Group;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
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
@SpringBootApplication
@EnableConfigurationProperties({Hero.class}) // 第三种方式
//@ConfigurationPropertiesScan(basePackages = "com.happy.domain") // 第四种方式
public class Chap03SpringbootConfigApplication {

    public static void main(String[] args) {
        SpringApplication.run(Chap03SpringbootConfigApplication.class, args);
    }

}
