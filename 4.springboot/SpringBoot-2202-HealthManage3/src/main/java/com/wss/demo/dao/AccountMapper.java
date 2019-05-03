package com.wss.demo.dao;

import com.wss.demo.domain.Account;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AccountMapper {

    /**
     * 查询账户
     * @param userId
     * @return
     */
    @Select("select balance from account where userId = #{userId}")
    int select(int userId);

    /**
     * 更新账户
     * @param account
     * @return
     */
    int update(Account account);
}