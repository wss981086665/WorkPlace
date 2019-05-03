package com.wss.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


//本实验主要是健康管理员端后台接口开发，主要功能有健康管理员对基本信息（姓名、性别、年龄、手机）的操作、
//		用户和健康管理员转账的功能。

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
