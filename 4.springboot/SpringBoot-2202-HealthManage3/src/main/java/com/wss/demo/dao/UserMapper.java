package com.wss.demo.dao;

import com.wss.demo.domain.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    /**
     * 查询用户
     * @param id
     * @return
     */
    @Select("select id, name, gender, age, doctorId from user where id = #{id}")
    User select(int id);

    /**
     * 新建用户
     * @param user
     * @return
     */
    @Insert("insert into user(name, gender,age, doctor_id) values(#{name}, #{gender}, #{age}, #{doctor.id})")
    int insert(User user);

    /**
     * 更新用户
     * @param user
     * @return
     */
    int update(User user);

    /**
     * 删除用户
     * @param id
     * @return
     */
    @Delete("delete from user where id = #{id}")
    int delete(int id);
}