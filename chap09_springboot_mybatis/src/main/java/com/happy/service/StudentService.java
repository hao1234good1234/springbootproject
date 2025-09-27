package com.happy.service;

import com.github.pagehelper.PageInfo;
import com.happy.model.Student;

public interface StudentService {
    PageInfo<Student> getStudentList(int pageNum, int pageSize);
}
