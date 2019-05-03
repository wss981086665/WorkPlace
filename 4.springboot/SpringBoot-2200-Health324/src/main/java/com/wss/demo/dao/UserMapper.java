package com.wss.demo.dao;

import com.wss.demo.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Mapper
@Component
public interface UserMapper {

    /**
     * 查询用户
     * @param user
     * @return
     */
    @Select("select id, name, gender, age, password from user " +
            " where name = #{name} and password = #{password}")
    User select(User user);
}