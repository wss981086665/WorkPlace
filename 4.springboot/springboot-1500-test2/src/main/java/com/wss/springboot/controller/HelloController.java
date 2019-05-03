package com.wss.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HelloController {

    @Autowired
    JavaMailSender mailSender;

    @GetMapping("/textfile")
    @ResponseBody
    public void text(){
        System.out.println("测试成功啦...");
    }

    @PostMapping("/user/email")
    public String contextLoads(@RequestParam("topic") String topic,
                             @RequestParam("content") String content) {
        SimpleMailMessage message = new SimpleMailMessage();
        //邮件设置
        message.setSubject(topic);
        message.setText(content);

        message.setTo("3045805635@qq.com");
        message.setFrom("981086665@qq.com");

        mailSender.send(message);
        System.out.println("发送成功...");
        return "content";
    }

}
