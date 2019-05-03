package com.wss.demo.mapper;

import com.wss.demo.domain.Sport;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SportMapper {

    /**
     * 创建运动
     * @param sport
     * @return
     */
    int insert(Sport sport);

    /**
     * 查询运动
     * @param id
     * @return
     */
    @Select("select id, name, description,consumeEnergy as consumeEnergy from sport where id = #{id}")
    Sport getById(int id);

    /**
     * 查询所有运动
     * @param
     * @return
     */
    @Select("select * from sport")
    List<Sport> getAll();

    /**
     * 更新运动
     * @param sport
     * @return
     */
    int update(Sport sport);

    /**
     * 删除运动
     * @param id
     * @return
     */
    @Delete("delete from sport where id = #{id}")
    int delete(int id);
}