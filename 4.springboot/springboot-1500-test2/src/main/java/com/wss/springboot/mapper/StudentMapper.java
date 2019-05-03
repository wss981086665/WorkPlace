package com.wss.springboot.mapper;

import com.wss.springboot.bean.Student;
import org.apache.ibatis.annotations.*;

@Mapper
public interface StudentMapper {

    @Select("SELECT * FROM student WHERE id=#{id}")
    public Student getStudentById(Integer id);

    @Insert("INSERT INTO student(name,gender,email,idcard,hobby) VALUES(#{name},#{gender},#{email},#{idcard},#{hobby})")
    public void insertStudent(Student student);

    @Update("UPDATE student SET name=#{name},gender=#{gender},email=#{email},idcard=#{idcard},hobby=#{hobby} WHERE id=#{id}")
    public void updateStudent(Student student);

    @Delete("DELETE FROM student WHERE id=#{id}")
    public void deleteStudentById(Integer id);

    @Select("SELECT * FROM student WHERE name=#{name}")
    public Student getStudentByName(String name);

}
