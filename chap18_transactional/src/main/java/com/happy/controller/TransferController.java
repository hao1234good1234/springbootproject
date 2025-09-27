package com.happy.controller;

import com.happy.mapper.AccountMapper;
import com.happy.service.TransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 模拟转账的controller
 * 通过请求参数 fromActNO、toActNO、money来完成转账
 */
@RestController
public class TransferController {
    @Autowired
    private TransferService transferService;

    @PostMapping("/transfer")
    public String transfer(@RequestParam String fromActNO, @RequestParam String toActNO, @RequestParam Double money) {
        // 正确调用
        transferService.transfer(fromActNO, toActNO, money);
        // 失效场景1
//        transferService.other(fromActNO, toActNO, money);
        return "转账成功";
    }
}
