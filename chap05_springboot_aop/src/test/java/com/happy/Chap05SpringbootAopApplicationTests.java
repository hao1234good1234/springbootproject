package com.happy;

import com.happy.service.StudentService;
import com.happy.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Chap05SpringbootAopApplicationTests {
    @Autowired
    private UserService userService;

    @Autowired
    private StudentService studentService;
//    @Test
//    void userServiceTest() {
//        userService.addUser();
//        userService.updateUser();
//    }
    @Test
    void studentServiceTest() {
        studentService.addStudent();
//        studentService.updateStudent();
    }

}
