package com.happy.service.impl;

import com.happy.entity.Student;
import com.happy.mapper.StudentMapper;
import com.happy.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public List<Student> getAllStudents() {
        List<Student> students = studentMapper.selectList();
        return students;
    }

    @Override
    public Student getStudent(Integer id) {
        Student student = studentMapper.selectByPrimaryKey(id);
        return student;
    }
}
