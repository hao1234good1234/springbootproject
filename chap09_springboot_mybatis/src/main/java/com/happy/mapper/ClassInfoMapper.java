package com.happy.mapper;

import com.happy.model.ClassInfo;

public interface ClassInfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(ClassInfo row);

    int insertSelective(ClassInfo row);

    ClassInfo selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(ClassInfo row);

    int updateByPrimaryKey(ClassInfo row);
}