package com.happy.Service.impl;

import lombok.extern.java.Log;
import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
// lombok日志注解: 使用 Slf4j 或 Log4j2
@Log4j2
public class UserServiceImpl {
    public void addUser() {
        log.info("添加用户");
        log.error("添加用户失败");
        log.debug("debug");
        log.warn("warn");
        log.trace("trace");
    }
}
