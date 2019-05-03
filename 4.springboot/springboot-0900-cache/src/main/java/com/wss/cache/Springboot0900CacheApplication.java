package com.wss.cache;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
*一、搭建基本环境
*  1.导入数据库文件
*  2.创建javaBean封装数据
*  3.整合MyBatis操作数据库
*      1.配置数据源
*      2.使用注解版的MyBatis
*           1)、@MapperScan指定需要扫描的mapper接口所在的包
*二、快速体验缓存
*     步骤:
*         1、开启基于注解的缓存@EnableCaching
*         2、标注缓存注解即可
*              @Cacheable
*              @CacheEvict
*              @CachePut
*三、整合radis作为缓存
*    1.安装radis，使用docker
*    2.引入radis的starter
*    配置radis
*/

@SpringBootApplication
public class Springboot0900CacheApplication {

	public static void main(String[] args) {
		SpringApplication.run(Springboot0900CacheApplication.class, args);
	}
}
