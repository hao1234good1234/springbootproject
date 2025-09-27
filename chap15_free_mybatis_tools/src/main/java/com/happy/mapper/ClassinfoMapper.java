package com.happy.mapper;

import com.happy.entity.Classinfo;

public interface ClassinfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Classinfo record);

    int insertSelective(Classinfo record);

    Classinfo selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Classinfo record);

    int updateByPrimaryKey(Classinfo record);
}