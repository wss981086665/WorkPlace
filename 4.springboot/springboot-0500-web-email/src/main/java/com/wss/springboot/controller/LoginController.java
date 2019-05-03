package com.wss.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpSession;

@Controller
public class LoginController {

    @PostMapping(value = "/user/login")
    public String login(@RequestParam("sendmail") String sendmail,
                        HttpSession session){
        session.setAttribute("loginUser",sendmail);
        return "index";
    }

}
