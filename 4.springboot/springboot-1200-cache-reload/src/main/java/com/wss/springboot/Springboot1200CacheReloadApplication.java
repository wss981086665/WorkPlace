package com.wss.springboot;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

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
 *    默认使用的是ConcurrentMapCacheManager==ConcurrentMapCache;将数据保存在ConcurrentMap<Object,Object中>
 *        实际开发中使用缓存中间件:redis、memcached、ehcache;
 *三、整合radis作为缓存
 *    1.安装radis，使用docker
 *    2.引入radis的starter
 *    3.配置radis
 *    4.测试缓存
 *          原理:CacheManager===Cache缓存组件来实际给换存中存取数据
 *          1)、引入redis的starter,容器中保存的是RedisCacheMansger;
 *          2)、RedisCacheManager帮我们创建RediaCache来作为缓存组件
 *          3)、默认数据保存k-v都是Object;利用序列化保存;如何保存为json
 *                1.引入的redis的starter。CacheManager变为RedisCacheManager;
 *                2.默认的RedisCacheManager<Object,Object>是默认使用jdk的序列化机制
 *          4)、自定义CacheManager
 *
 */

/*
*重点:
*个人理解 EmployeeMapper是定义增删改查方法的接口**************************************************
*         EmployeeService是EmployeeMapper接口方法的实现类*****************************************
*         EmployeeController是调用EmployeeService中方法的具体操作类********************************
* */

@MapperScan("com.wss.springboot.mapper")
@SpringBootApplication
@EnableCaching
public class Springboot1200CacheReloadApplication {

	public static void main(String[] args) {
		SpringApplication.run(Springboot1200CacheReloadApplication.class, args);
	}
}
