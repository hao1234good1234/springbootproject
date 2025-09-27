package com.happy.mapper;

import com.happy.entity.Account;

public interface AccountMapper {
    int deleteByPrimaryKey(String actNo);

    int insert(Account record);

    int insertSelective(Account record);

    Account selectByPrimaryKey(String actNo);

    int updateByPrimaryKeySelective(Account record);

    int updateByPrimaryKey(Account record);
}