package com.wss.springboot.repository;

import com.wss.springboot.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

//Dao
//继承JpaRepository来完成对数据库的操作
public interface UserRepository extends JpaRepository<User,Integer>{

}
