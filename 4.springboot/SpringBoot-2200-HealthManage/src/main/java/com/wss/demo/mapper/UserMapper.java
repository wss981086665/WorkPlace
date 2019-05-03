package com.wss.demo.mapper;

import com.wss.demo.domain.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper
@Component(value = "userMapper")
public interface UserMapper {

    /**
     * 通过id获取用户
     * @param id
     * @return
     */
    @Select("select id, name, gender, age, phone, phone, job, address,createTime " +
            "from user where id = #{id};")
    public User getById(int id);

    /**
     * 获取所有用户
     * @return
     */
    @Select("select id, name, gender, age, phone, phone, job, address,createTime from user")
    public List<User> getAll();

    /**
     * 创建用户
     * @param user
     * @return
     */
    @Insert("insert into user(name, gender, age, phone, job, address, createTime) " +
            "values(#{name}, #{gender}, #{age}, #{phone}, #{job}, #{address}, #{createTime})")
    public int insert(User user);

    /**
     * 通过id更新用户
     * @param user
     * @return
     */
    public int update(User user);

    /**
     * 删除用户
     * @param id
     * @return
     */
    @Delete("delete from user where id = #{id}")
    public int delete(int id);

}