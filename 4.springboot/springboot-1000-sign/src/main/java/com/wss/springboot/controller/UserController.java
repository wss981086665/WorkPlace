package com.wss.springboot.controller;

import com.wss.springboot.entity.User;
import com.wss.springboot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//实现增删改查
@Controller
@RestController
public class UserController {

    @Autowired
    UserRepository userRepository;

    @GetMapping("/user")
    public String insertUser(User user){
        User save = userRepository.save(user);
        return "<h1 align='center'>thank</h1>";
    }

}