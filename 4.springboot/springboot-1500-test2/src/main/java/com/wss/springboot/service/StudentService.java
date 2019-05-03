package com.wss.springboot.service;

import com.wss.springboot.bean.Student;
import com.wss.springboot.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentMapper studentMapper;

    @Cacheable(value = "emp")
    public Student getStudentById(Integer id){
        System.out.println("查询"+id+"号学生");
        Student emp = studentMapper.getStudentById(id);
        return emp;
    }

    public Student insert(Student student){
        studentMapper.insertStudent(student);
        return student;
    }

    @CachePut(value = "emp",key = "#result.id")         //必须有key值
    public Student update(Student student){
        System.out.println("updateEmp"+student);
        studentMapper.updateStudent(student);
        return student;
    }

    public void deleteStudent(Integer id){
        studentMapper.deleteStudentById(id);
        System.out.println("删除"+id+"号学生");
    }

    @Cacheable(value = "emp")
    public Student getStudentByName(String name){
        System.out.println("查询结果:"+name);
        Student emp = studentMapper.getStudentByName(name);
        return emp;
    }

}
