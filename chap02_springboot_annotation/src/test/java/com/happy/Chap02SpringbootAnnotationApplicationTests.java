package com.happy;

import com.happy.configuration.DBAutoConfig;
import com.happy.configuration.DBConfig;
import com.happy.configuration.DatabaseConfig;
import com.happy.domain.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Chap02SpringbootAnnotationApplicationTests {




    @Autowired
//    @Qualifier("user2")
    private User user;

    @Autowired
    private DatabaseConfig databaseConfig;

    @Autowired
    private DBConfig dbConfig;

    @Autowired
    private DBAutoConfig dbAutoConfig;

    @Test
    void testPersonCreation() {
        System.out.println( user);
        System.out.println(databaseConfig);
        System.out.println(dbConfig);
        System.out.println(dbAutoConfig.getDBConfig());
    }

}
