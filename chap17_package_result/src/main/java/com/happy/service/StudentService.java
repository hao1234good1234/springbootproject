package com.happy.service;

import com.happy.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();
    Student getStudent(Integer id);
}
