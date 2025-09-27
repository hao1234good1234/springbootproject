package com.happy.service.impl;

import com.happy.annotation.Tx;
import com.happy.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentServiceImpl implements StudentService {

    @Override
    @Tx(value = "add")
    public Integer addStudent() {
        System.out.println("addStudent");
        int i = 1/0;
        return 1;
    }

    @Override
//    @Tx(value = "update")
    public Integer updateStudent() {
        System.out.println("updateStudent");
        return 1;
    }

    @Override
    public List<String> queryStudents() {
        System.out.println("queryStudents");
        return List.of();
    }
}
