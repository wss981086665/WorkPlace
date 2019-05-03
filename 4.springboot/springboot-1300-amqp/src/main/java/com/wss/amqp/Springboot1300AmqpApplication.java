package com.wss.amqp;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
* 自动配置
*  1、RabbitAutoConfiguration
*  2.有自动配置的连接工厂ConnectionFactory;
*  3.RabbitProperties封装了RabbitMQ的配置
*  4、RabbitTemplate,给RabbitMQ发送和接收消息
*  5、AmqpAdmin:RabbitMQ系统管理功能组件
*  6.@EnableRabbit + @RabbitListener 监听消息队列的内容
* */

@EnableRabbit   //开启基于注解的Rabbit模式
@SpringBootApplication
public class Springboot1300AmqpApplication {

	public static void main(String[] args) {
		SpringApplication.run(Springboot1300AmqpApplication.class, args);
	}
}
