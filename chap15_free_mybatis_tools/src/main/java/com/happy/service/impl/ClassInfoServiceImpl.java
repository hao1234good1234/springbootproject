package com.happy.service.impl;

import com.happy.entity.Classinfo;
import com.happy.mapper.ClassinfoMapper;
import com.happy.service.ClassInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClassInfoServiceImpl implements ClassInfoService {
    @Autowired
    private ClassinfoMapper classinfoMapper;

    @Override
    public Classinfo selectById(Integer id) {
        Classinfo classinfo = classinfoMapper.selectByPrimaryKey(id);
        return classinfo;
    }

    @Override
    public int insert(Classinfo classinfo) {
        return classinfoMapper.insert(classinfo);
    }

    @Override
    public int update(Classinfo classinfo) {
        return classinfoMapper.updateByPrimaryKey(classinfo);
    }

    @Override
    public int delete(Integer id) {
        return classinfoMapper.deleteByPrimaryKey(id);
    }
}
