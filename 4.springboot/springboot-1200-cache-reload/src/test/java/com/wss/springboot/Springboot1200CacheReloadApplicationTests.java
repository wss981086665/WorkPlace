package com.wss.springboot;

import com.wss.springboot.bean.Employee;
import com.wss.springboot.mapper.EmployeeMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.test.context.junit4.SpringRunner;

//******************本Test程序主要为测试Redis程序代码

@RunWith(SpringRunner.class)
@SpringBootTest
public class Springboot1200CacheReloadApplicationTests {

	@Autowired
	EmployeeMapper employeeMapper;

	@Autowired
	StringRedisTemplate stringRedisTemplate;      //操作k-v都是字符串的

	@Autowired
	RedisTemplate redisTemplate;                  //操作k-v都是对象的

	@Autowired
	RedisTemplate<Object,Employee> empRedisTemplate;

	/*
	* Redis常见的5大数据类型
	*    String(字符串)、List(列表)、Set(集合)、Hash(散列)、ZSet(有序集合)
	*    stringRedisTemplate.opsForValue():用来简化操作String(字符串)
	*    stringRedisTemplate.opsForList():用来简化操作List(列表)
	*    stringRedisTemplate.opsForSet():用来简化操作Set(集合)
	*    stringRedisTemplate.opsForHash():用来简化操作Hash(散列)
	*    stringRedisTemplate.opsForZSet():用来简化操作ZSet(有序集合)
	* */
	@Test
	public void test01(){
	//1.给Redis中保存数据
//		stringRedisTemplate.opsForValue().append("msg","hello");

    //2.查去Redis中数据
//		String msg = stringRedisTemplate.opsForValue().get("msg");
//		System.out.println(msg);

//		stringRedisTemplate.opsForList().leftPush("mylist","1");
//		stringRedisTemplate.opsForList().leftPush("mylist","2");
	}

	//测试保存对象
	@Test
	public void test02(){
		Employee empById = employeeMapper.getEmpById(2);
		//默认保存对象使用jdk序列化机制，序列化后的数据保存到redis中
//		redisTemplate.opsForValue().set("emp-01",empById);
		//1.将数据以json的方式保存
		  //(1)自己将对象转为json
		  //(2)redisTemplate
		empRedisTemplate.opsForValue().set("emp-01",empById);
	}

	@Test
	public void contextLoads() {

		Employee empById = employeeMapper.getEmpById(1);
		System.out.println(empById);

	}

}
