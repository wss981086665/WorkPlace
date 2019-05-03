package com.wss.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//本实验主要是基于 redis 实现单点登录。早期互联网应用由于用户少、访问量低，多个系统的代码可以部署在一台机器中，
//		所以 session 可以直接共享。但是随着互联网的发展，现如今大型网站均是分布式系统，session 无法再像以
//		前那样共享。单点登录就是在这样多系统共存的环境下，实现一次登录，多次访问不同的互信的系统，单点登录
//		可以简化用户操作，提高友好性。
//
//		单点登录可以有多种实现方式，本实验采用 token+ redis 方式实现。在用户第一次访问后端接口时直接跳到登录
//		页面，使用账号、密码验证用户真实性，验证成功后，后端返回给用户随机产生的 token（存储在 redis 中）。
//		随后，用户访问后端的接口都要携带这个 token，使用 token 来验证用户的有效性。用户注销时，token 从
//		redis 中删除。

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
