package com.wss.springboot;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.wss.springboot.mapper")
@SpringBootApplication
public class Springboot0600Test1Application {

	public static void main(String[] args) {
		SpringApplication.run(Springboot0600Test1Application.class, args);
	}
}
