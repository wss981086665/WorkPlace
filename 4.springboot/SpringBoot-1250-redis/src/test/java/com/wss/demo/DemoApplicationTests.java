package com.wss.demo;

import com.wss.demo.bean.Employee;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class DemoApplicationTests {

	@Autowired
	StringRedisTemplate stringRedisTemplate;   //操作 k - v 都是字符串

	@Autowired
	RedisTemplate redisTemplate;               // k - v 都是对象

	@Autowired
	RedisTemplate<Object, Employee> empRedisTemplate;

	/*
	Redis常见的五大数据类型
	* String(字符串)、List(列表)、Set(集合)、Hash(散列)、ZSet(有序集合)
	*   stringRedisTemplate.opsForValue() [String (字符串)]
	*   stringRedisTemplate.opsForList() [List (列表)]
	*   ...
	* */
	@Test
	public void test1() {
		// 添加数据
		stringRedisTemplate.opsForValue().append("msg","hello");
		// 获取数据
		String msg = stringRedisTemplate.opsForValue().get("msg");
//		System.out.println(msg);
	}

	// 测试保存对象
	@Test
	public void test2() {

		Employee employee = new Employee(1,"wss",18);
		// 默认如果保存对象，使用jdk序列化机制，序列化后的数据保存到redis中
//		redisTemplate.opsForValue().set("object-01",employee);
		// 1、将数据以json的方式保存
		//    (1)自己将对象转为json
		//    (2)redisTemplate有默认的序列化规则
		empRedisTemplate.opsForValue().set("emp-01",employee);

	}

	@Test
	public void contextLoads() {
	}

}
