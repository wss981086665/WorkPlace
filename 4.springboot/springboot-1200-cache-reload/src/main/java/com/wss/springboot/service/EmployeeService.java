package com.wss.springboot.service;

import com.wss.springboot.bean.Employee;
import com.wss.springboot.mapper.EmployeeMapper;
import org.apache.ibatis.annotations.Insert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

// 如果有此注解并且指定cacheNames="emp"，下面的方法均不需要指定value="emp"
// 如果指定cacheManage="employeeCacheManager"，则此文件内均使用employeeCacheManager作为cacheManage
// @CacheConfig(cacheNames="emp",cacheManage="employeeCacheManager")
@Service
public class EmployeeService {

    @Autowired
    EmployeeMapper employeeMapper;

    @Cacheable(value = {"emp","xxx"} /*,keyGenerator = "myKeyGenerator"*/  )
    public Employee getEmp(Integer id){
        System.out.println("查询"+id+"号员工");
        Employee emp = employeeMapper.getEmpById(id);
        return emp;
    }

    /*
    *@CachePut:即调用方法，又更新缓存数据
    * 修改了数据库的某个数据，同时更新缓存;
    * 运行时机:
    *    1.先调用目标方法
    *    2.把调用方法的结果缓存起来
    *  测试步骤
    *    1.查询一号员工，查到的结果会放到缓存中
    *    2.以后查询还是之前的结果
    *    3.更新1号员工？【lastName:zhangsna;gender:0】
    *                 将方法的返回值也放进缓存了；
    *                 key:传入的employee对象  值：返回的employee对象
    *                 ***必须要指定id-->key = "#employee.id";
    *                         或者是-->key = "#result.id";使用返回后的id
    *                    @Cacheable是不能用#result
    */
    @CachePut(value = "emp",key = "#result.id")         //必须有key值
    public Employee updateEmp(Employee employee){
        System.out.println("updateEmp"+employee);
        employeeMapper.updateEmp(employee);
        return employee;
    }

    /*
    * @CacheEvict缓存清除
    * key:指定清楚的数据
    * */
    @CacheEvict(value = "emp",key = "#id")
    public void deleteEmp(Integer id){
        System.out.println("deleteEmp"+id);
//        employeeMapper.deleteEmpById(id);
    }

    /*
    * @Caching当有些方法的缓存规则比较复杂的时候，使用Caching注解来指定多个复杂规则
    * */
    @Cacheable(value = {"emp"},key = "#id")
    @Caching(
            cacheable = {
                    @Cacheable(value = "emp",key = "#lastName")
            },
            put = {
                    @CachePut(value = "emp",key = "#result.id"),
                    @CachePut(value = "emp",key = "#result.email")
            }
    )
    public Employee getEmpByLastName(String lastName){
        return employeeMapper.getEmpByLastName(lastName);
    }

}
