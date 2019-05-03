package com.wss.user.service;

import com.alibaba.dubbo.config.annotation.Reference;
import com.wss.ticket.service.TicketService;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Reference      //远程引用
    TicketService ticketService;

    public void hello(){
        String ticket = ticketService.getTicket();
        System.out.println("买到票了:"+ticket);
    }

}
