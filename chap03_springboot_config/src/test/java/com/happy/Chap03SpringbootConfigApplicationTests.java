package com.happy;

import com.happy.config.MysqlConfig;
import com.happy.config.RedisConfig;
import com.happy.config.ThirdConfig;
import com.happy.domain.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Chap03SpringbootConfigApplicationTests {
    @Autowired
    private Hero hero;
    @Autowired
    private User user;
    @Autowired
    private RedisConfig redisConfig;
    @Autowired
    private MysqlConfig mysqlConfig;
    @Autowired
    private MyApp myApp;
    @Autowired
    private ThirdClass thirdClass;
    @Autowired
    private Group group;
    @Test
    void contextLoads() { 
        System.out.println(hero);
        System.out.println(user);
        String redisInfo = redisConfig.getRedisInfo();
        System.out.println("redisInfo = " + redisInfo);
        String mysqlInfo = mysqlConfig.getMysqlInfo();
        System.out.println("mysqlInfo = " + mysqlInfo);
        System.out.println("myApp = " + myApp);
        System.out.println("thirdClass = " + thirdClass);
        System.out.println("group = " + group);
    }

}
