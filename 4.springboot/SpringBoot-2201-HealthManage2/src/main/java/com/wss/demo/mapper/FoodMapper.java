package com.wss.demo.mapper;

import com.wss.demo.domain.Food;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface FoodMapper {

    /**
     * 创建食物
     * @param food
     * @return
     */
    @Insert("insert into food(name, description, food_energy) values(#{name}, #{description}, #{foodEnergy})")
    int insert(Food food);

    /**
     * 查询食物
     * @param id
     * @return
     */
    @Select("select id, name, description,foodEnergy as foodEnergy from food where id = #{id}")
    Food getById(int id);

    /**
     * 查询所有食物
     * @param
     * @return
     */
    @Select("select id, name, description,foodEnergy as foodEnergy from food")
    List<Food> getAll();

    /**
     * 更新食物
     * @param food
     * @return
     */
    int update(Food food);

    /**
     * 删除食物
     * @param id
     * @return
     */
    @Delete("delete from food where id = #{id};")
    int delete(int id);
}