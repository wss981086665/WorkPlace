package com.wss.elastic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * springBoot默认支持两种技术来和ES交互;
 * 1、Jest（默认不生效）
 *     需要导入jest的工具包(io.searchbox.client.JestClient)
 * 2、SpringData ElasticSearch[ES版本有可能不合适]
 *        版本适配：
 *            1).升级springboot版本
 *            2）安装对应版本的ES
 *     1)、Client 节点信息clusterNodes:clusterName
 *     2)、ElasticsearchTemplate
 *     3)、编写一个ElsticsearchRespository的子接口来操作ES;
 *  两种方法
 *  1）、编写一个ElsticsearchRespository
 */

@SpringBootApplication
public class Springboot03ElasticApplication {

	public static void main(String[] args) {
		SpringApplication.run(Springboot03ElasticApplication.class, args);
	}
}
