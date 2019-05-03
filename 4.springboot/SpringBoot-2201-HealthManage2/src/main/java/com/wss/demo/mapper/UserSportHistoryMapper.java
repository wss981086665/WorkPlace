package com.wss.demo.mapper;

import com.wss.demo.domain.EnergyDate;
import com.wss.demo.domain.UserSportHistory;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserSportHistoryMapper {

    // 记录用户运动
    @Insert("insert into user_sport_history userId, sportId, sportTime, collectDate) " +
            "values (#{userId}, #{sport.id}, #{sportTime}, #{collectDate})")
    public int insert(UserSportHistory userSportHistory);

    // 获取指定用户所有运动记录
    @Select("select id,userId,sportId,sportTime,collectDate " +
            "from user_sport_history where userId = #{userId}")
    public List<UserSportHistory> getAll(int userId);

    //  获取指定用户每日的运动消耗能量
    @Select("select sum(sportTime * consumeEenergy) as sumConsumeEnergy, collectDate " +
            "from user_sport_history u join sport s on u.sportId = s.id " +
            "where userId = #{userId} group by collectDate")
    public List<EnergyDate> getSumConsumeEnergy(int userId);

}