package com.wss.springboot.controller;

import com.wss.springboot.bean.Student;
import com.wss.springboot.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/user/{id}")
    public Student getStudent(@PathVariable("id") Integer id){
        Student student = studentService.getStudent(id);
        return student;
    }
}
