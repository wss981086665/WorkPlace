package com.wss.springboot.mapper;

import com.wss.springboot.bean.Employee;
import org.apache.ibatis.annotations.Mapper;

//Employee数据库增删改查接口

@Mapper
public interface EmployeeMapper {

    public Employee getEmpById(Integer id);

    public void insertEmp(Employee employee);

}
