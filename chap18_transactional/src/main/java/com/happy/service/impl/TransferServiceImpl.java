package com.happy.service.impl;

import com.happy.entity.Account;
import com.happy.exception.TransferException;
import com.happy.mapper.AccountMapper;
import com.happy.service.TransferService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;

@Slf4j
@Service
public class TransferServiceImpl implements TransferService {
    @Autowired
    private AccountMapper accountMapper;

    // 模拟事务失效场景1：自调用
    public void other(String fromActNO, String toActNO, Double money){
        transfer(fromActNO, toActNO, money);
    }

    // 模拟事务失效场景2：捕获异常
    /*@Transactional
    @Override
    public void transfer(String fromActNO, String toActNO, Double money) {
        Account fromAct = accountMapper.selectByPrimaryKey(fromActNO);
        Double balance = fromAct.getBalance();
        if (balance < money) {
            throw new TransferException("余额不足");
        }
        fromAct.setBalance(balance - money);
        Account toAct = accountMapper.selectByPrimaryKey(toActNO);
        toAct.setBalance(toAct.getBalance() + money);

        try {
            int i = accountMapper.updateByPrimaryKey(fromAct);
            int j = 1/0;
            i += accountMapper.updateByPrimaryKey(toAct);
            if (i != 2) {
                throw new TransferException("转账失败");
            }
        } catch (Exception e) {
           log.info("转账异常");
        }
    }*/

    // 模拟事务失效场景3：异常类型不匹配 抛出的异常类型和声明的异常类型不一致
//    @Transactional(rollbackFor = TransferException.class)
//    @Override
//    public void transfer(String fromActNO, String toActNO, Double money){
//        Account fromAct = accountMapper.selectByPrimaryKey(fromActNO);
//        Double balance = fromAct.getBalance();
//        if (balance < money) {
//            throw new TransferException("余额不足");
//        }
//        fromAct.setBalance(balance - money);
//        Account toAct = accountMapper.selectByPrimaryKey(toActNO);
//        toAct.setBalance(toAct.getBalance() + money);
//
//        int i = accountMapper.updateByPrimaryKey(fromAct);
//        // 模拟抛出不一样的异常
//        if (i == 1) {
//            throw new IOException("模拟抛出的异常");
//        }
//        i += accountMapper.updateByPrimaryKey(toAct);
//        if (i != 2) {
//            throw new TransferException("转账失败");
//        }
//
//    }

    @Transactional
    @Override
    public void transfer(String fromActNO, String toActNO, Double money) {
        Account fromAct = accountMapper.selectByPrimaryKey(fromActNO);
        Double balance = fromAct.getBalance();
        if (balance < money) {
            throw new TransferException("余额不足");
        }
        fromAct.setBalance(balance - money);
        Account toAct = accountMapper.selectByPrimaryKey(toActNO);
        toAct.setBalance(toAct.getBalance() + money);
        int i = accountMapper.updateByPrimaryKey(fromAct);
        i += accountMapper.updateByPrimaryKey(toAct);
        if (i != 2) {
            throw new TransferException("转账失败");
        }
    }
}
