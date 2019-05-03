package com.wss.amqp.service;

import com.wss.amqp.bean.Book;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @RabbitListener(queues = "atguigu.news")  //想要RabbitListener起作用,需要开启基于注解的Rabbit模式(主程序中标注@EnableRabbit)
    public void receive(Book book){
        System.out.println("收到消息"+book);
    }

}
