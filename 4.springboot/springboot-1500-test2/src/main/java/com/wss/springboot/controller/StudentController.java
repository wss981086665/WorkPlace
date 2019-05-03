package com.wss.springboot.controller;

import com.wss.springboot.bean.Student;
import com.wss.springboot.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServlet;

@RestController
public class StudentController extends HttpServlet{

    @Autowired
    StudentService studentService;

    @GetMapping("/user/{id}")
    public String getStudentById(@PathVariable("id") Integer id){
        Student student = studentService.getStudentById(id);
        String s = student.toString();
        return s;
    }

    @PostMapping(value = "/user/insert")
    public Student insertStudent(Student student){
        studentService.insert(student);
        return student;
    }

    @GetMapping("/user/update")
    public Student updateStudent(Student student){
        Student update = studentService.update(student);
        return student;
    }

    @GetMapping("/user/delete")
    public void deleteStudent(Integer id){
        studentService.deleteStudent(id);
    }

//    @GetMapping("/user/getByName")
//    public String getStudentByName(String name,
//                                   HttpSession session){
//        Student student = studentService.getStudentByName(name);
//        String a = student.toString();
//        session.setAttribute("mbg",a);
//        return "information";
//    }
}
