package com.happy;

import com.happy.entity.Classinfo;
import com.happy.service.ClassInfoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest
class Chap15FreeMybatisToolsApplicationTests {
    @Autowired
    private ClassInfoService classInfoService;

    @Test
    void contextLoads() {
        Classinfo classinfo = classInfoService.selectById(111);
        System.out.println("classinfo = " + classinfo);
        int insert = classInfoService.insert(new Classinfo("class3", new Date()));
        System.out.println("insert = " + insert);
        int update = classInfoService.update(new Classinfo(111, new Date(),"class89"));
        System.out.println("update = " + update);
        int delete = classInfoService.delete(112);
        System.out.println("delete = " + delete);
    }

}
