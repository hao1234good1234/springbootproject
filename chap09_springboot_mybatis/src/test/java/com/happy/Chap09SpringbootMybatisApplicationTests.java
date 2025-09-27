package com.happy;

import com.github.pagehelper.PageInfo;
import com.happy.mapper.ClassInfoMapper;
import com.happy.mapper.StudentMapper;
import com.happy.model.ClassInfo;
import com.happy.model.Student;
import com.happy.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Date;

@SpringBootTest
class Chap09SpringbootMybatisApplicationTests {
    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private ClassInfoMapper classInfoMapper;
    @Autowired
    private StudentService studentService;

    @Test
    void contextLoads() {
        Student student = studentMapper.selectByPrimaryKey(1);
        System.out.println("student = " + student);
        ClassInfo classInfo = classInfoMapper.selectByPrimaryKey(111);
        System.out.println("classInfo = " + classInfo);
        Date createdTime = classInfo.getCreatedTime();
        System.out.println(createdTime);
    }

//    @Test
//    void testPage() {
//        int pageNUm = 1;
//        int pageSize = 10;
//        PageInfo<Student> pageInfo = studentService.getStudentList(pageNUm, pageSize);
//        System.out.println("总页数 pageInfo.getPages() = " + pageInfo.getPages());
//        System.out.println("总条数 pageInfo.getTotal() = " + pageInfo.getTotal());
//        pageInfo.getList().forEach(System.out::println);
//    }

}
