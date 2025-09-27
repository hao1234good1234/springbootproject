package com.happy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
//@ServletComponentScan(value = {"com.happy.servlet", "com.happy.filter", "com.happy.listener"})
public class Chap07SpringbootMvcFilterListenerApplication {

	public static void main(String[] args) {
		SpringApplication.run(Chap07SpringbootMvcFilterListenerApplication.class, args);
	}

}
