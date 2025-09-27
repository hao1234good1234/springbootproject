package com.happy.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.happy.constant.CommonConstant;
import com.happy.entity.Student;
import com.happy.enums.CodeEnum;
import com.happy.result.Result;
import com.happy.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;
    @GetMapping("/list/{pageNum}")
    public PageInfo<Student> list(@PathVariable int pageNum) {
        PageHelper.startPage(pageNum, CommonConstant.PAGE_SIZE);
        List<Student> allStudents = studentService.getAllStudents();
        PageInfo<Student> pageInfo = new PageInfo<>(allStudents);
        return pageInfo;
    }

    @GetMapping("/result/list/{pageNum}")
    public Result<PageInfo<Student>> getAllStudents(@PathVariable int pageNum) {
        PageHelper.startPage(pageNum, 5);
        List<Student> allStudents = studentService.getAllStudents();
        PageInfo<Student> pageInfo = new PageInfo<>(allStudents);
        return Result.success(pageInfo);
    }

    @GetMapping("/result/one/{id}")
    public Result<Student> getOne(@PathVariable int id) {
        Student student = studentService.getStudent(id);
        if (student == null) {
            return Result.fail(CodeEnum.NOT_FOUND);
        }
        return Result.success(student);
    }

}
