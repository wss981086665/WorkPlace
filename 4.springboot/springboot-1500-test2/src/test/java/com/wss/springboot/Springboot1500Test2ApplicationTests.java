package com.wss.springboot;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest
public class Springboot1500Test2ApplicationTests {

	@Test
	public void contextLoads() {
		//记录器
		Logger logger = LoggerFactory.getLogger(getClass());
		logger.trace("这是trace信息...");
		logger.info("这是info信息...");

	}

}
