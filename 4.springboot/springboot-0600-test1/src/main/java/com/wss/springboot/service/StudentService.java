package com.wss.springboot.service;

import com.wss.springboot.bean.Student;
import com.wss.springboot.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentMapper studentMapper;

    public Student getStudent(Integer id){
        System.out.println("查询"+id+"号员工");
        Student emp = studentMapper.getStudent(id);
        return emp;
    }

    public Student insert(Student student){
        studentMapper.insertStudent(student);
        return student;
    }

}
