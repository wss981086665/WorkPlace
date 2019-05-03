package com.wss.demo.mapper;

import com.wss.demo.domain.UserIndex;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserIndexMapper {

    // 获取指定用户所有生理指标
    @Select("select id,indexType as indexType,indexContent as indexContent,collectDate as collectDate " +
            "from user_index where userId = #{userId}")
    List<UserIndex> getById(int userId);

}