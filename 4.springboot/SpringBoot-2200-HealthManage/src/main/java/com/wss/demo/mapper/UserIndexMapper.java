package com.wss.demo.mapper;

import com.wss.demo.domain.UserIndex;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper
@Component(value = "userIndexMapper")
public interface UserIndexMapper {

    /**
     * 通过用户id和指标类型获取用户的所有指标
     * @param userIndex
     * @return
     */
    @Select("SELECT id,indexContent as indexContent,collectDate as collectDate " +
            "from user_index where userId = #{userId} and indexType = #{indexType}")
    public List<UserIndex> getById(UserIndex userIndex);

    /**
     * 创建用户生理指标数据
     * @param userIndex
     * @return
     */
    @Insert("insert into user_index(userId, indexType, indexContent, collectDate) " +
            "values(#{userId}, #{indexType}, #{indexContent}, #{collectDate})")
    public int insert(UserIndex userIndex);

    /**
     * 更新用户生理指标数据
     * @param userIndex
     * @return
     */
    public int update(UserIndex userIndex);

    /**
     * 删除用户生理指标数据
     * @param userIndexId
     * @return
     */
    @Delete("delete from user_index where id = #{id}")
    public int delete(int userIndexId);

}