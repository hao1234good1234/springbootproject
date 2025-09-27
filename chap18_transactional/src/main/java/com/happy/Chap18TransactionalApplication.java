package com.happy;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.happy.mapper")
public class Chap18TransactionalApplication {

	public static void main(String[] args) {
		SpringApplication.run(Chap18TransactionalApplication.class, args);
	}

}
