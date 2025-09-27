package com.happy.service;

import com.happy.entity.Classinfo;

public interface ClassInfoService {
    Classinfo selectById(Integer id);
    int insert(Classinfo classinfo);
    int update(Classinfo classinfo);
    int delete(Integer id);
}
