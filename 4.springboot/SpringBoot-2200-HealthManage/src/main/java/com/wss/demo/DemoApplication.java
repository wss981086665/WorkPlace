package com.wss.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 本实验主要是用户端后台接口开发
// 主要功能有用户基本信息（姓名、性别、年龄、手机）的操作、用户日常生理指标（心率、血压、血糖、血脂、体重）的操作。

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
