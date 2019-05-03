package com.wss.demo.mapper;

import com.wss.demo.domain.EnergyDate;
import com.wss.demo.domain.UserFoodHistory;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserFoodHistoryMapper {

    // 记录用户饮食
    @Insert("insert into user_food_history (userId, foodId, foodQuantity, collectDate) " +
            "values (#{userId}, #{food.id}, #{foodQuantity}, #{collectDate})")
    public int insert(UserFoodHistory userFoodHistory);

    // 获取指定用户所用饮食记录
    @Select("select d,user_id,foodId,foodQuantity,collectDate from user_food_history where userId = #{userId}")
    public List<UserFoodHistory> getAll(int userId);

    // 获取指定用户每日的摄入能量
    @Select("select sum(foodQuantity * foodEnergy / 500) as sumFoodEnergy, collectDate " +
            "from user_food_history u join food f on u.foodId = f.id " +
            "where userId = #{userId} group by collectDate")
    public List<EnergyDate> getSumFoodEnergy(int userId);

}