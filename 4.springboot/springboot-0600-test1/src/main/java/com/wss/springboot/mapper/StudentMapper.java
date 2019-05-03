package com.wss.springboot.mapper;

import com.wss.springboot.bean.Student;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StudentMapper {

    @Select("SELECT * FROM student WHERE id=#{id}")
    public Student getStudent(Integer id);

    @Insert("INSERT INTO student(name,gender,email,idcard,hobby) VALUES(#{name},#{gender},#{email},#{idcard},#{hobby})")
    public void insertStudent(Student student);

}
