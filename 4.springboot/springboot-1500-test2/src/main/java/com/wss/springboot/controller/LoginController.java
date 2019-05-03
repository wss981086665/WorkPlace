package com.wss.springboot.controller;

import com.wss.springboot.bean.Student;
import com.wss.springboot.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.thymeleaf.util.StringUtils;

import javax.servlet.http.HttpSession;
import java.util.Map;

@Controller
public class LoginController {

    @Autowired
    StudentService studentService;

    @PostMapping(value = "/user/content")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String passwoed,
                        Map<String,Object> map,
                        HttpSession session){
        if(!StringUtils.isEmpty(username) && "123456".equals(passwoed)){
            session.setAttribute("loginUser",username);
            session.setAttribute("msg",username);
            return "redirect:/content.html";
        }else {
            //登录失败
            map.put("msg","用户名密码错误");
            return "redirect:/main.html";
        }
    }

    @RequestMapping("user/content/a")
    public String content(){
        return "content";
    }

    @GetMapping("/user/getByName")
    public String getStudentByName(String name,
                                   HttpSession session){
        Student student = studentService.getStudentByName(name);
        String a = student.toString();
        session.setAttribute("mbg",a);
        return "information";
    }
}
