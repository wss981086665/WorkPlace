package com.wss.springboot.controller;

import com.wss.springboot.dao.EmployeeDao;
import com.wss.springboot.entities.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Collection;

@Controller
public class EmployeeController {

    @Autowired
    EmployeeDao employeeDao;

    //查询所有员工返回列表页面
    @GetMapping("/emps")
    public String list(Model madel){

        Collection<Employee> employees = employeeDao.getAll();

        //放在请求域中共享

        //thymeleaf默认就会拼串
        //calsspath:/templates/xxx.html
        return "emp/list";

    }

}
