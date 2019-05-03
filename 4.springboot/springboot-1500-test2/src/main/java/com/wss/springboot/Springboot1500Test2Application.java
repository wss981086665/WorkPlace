package com.wss.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Springboot1500Test2Application {

	public static void main(String[] args) {
		SpringApplication.run(Springboot1500Test2Application.class, args);
	}
}
