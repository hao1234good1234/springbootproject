package com.happy;

import lombok.extern.java.Log;
import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Log4j2
public class Chap04SpringbootValidationApplication {

    public static void main(String[] args) {
        SpringApplication.run(Chap04SpringbootValidationApplication.class, args);
        log.info("启动成功");
        log.error("启动失败");
        log.warn("启动警告");
        log.debug("启动调试");
    }

}
