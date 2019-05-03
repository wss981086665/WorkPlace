package com.wss.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LoginController {

    @RequestMapping("/user/login")
    public String sign(){
        return "content";
    }

    @RequestMapping({"/","/index.html"})
    public String login(){
        return "login";
    }

}
