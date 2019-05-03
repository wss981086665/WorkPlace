package com.wss.demo.dao;

import com.wss.demo.domain.Doctor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface DoctorMapper {

    /**
     * 查询健康管理员
     * @param id
     * @return
     */
    @Select("select id, name, gender, education, certificateId from doctor where id = #{id}")
    Doctor select(int id);

    /**
     * 新建健康管理员
     * @param doctor
     * @return
     */
    @Insert("insert into doctor(name, gender, education, certificateId) values(#{name}, #{gender}, #{education}, #{certificateId})")
    int insert(Doctor doctor);

    /**
     * 更新健康管理员
     * @param doctor
     * @return
     */
    int update(Doctor doctor);

    /**
     * 删除健康管理员
     * @param id
     * @return
     */
    @Delete("delete from doctor where id = #{id}")
    int delete(int id);
}