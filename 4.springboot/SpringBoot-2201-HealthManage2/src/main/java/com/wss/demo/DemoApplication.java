package com.wss.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//本节实验依然是用户端后台接口开发，主要有三大功能:
//
//		记录用户饮食情况。
//		记录用户运动情况。
//		显示用户主要生理指标与用户饮食、运动关系，以此来指导用户合理饮食和运动。

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
