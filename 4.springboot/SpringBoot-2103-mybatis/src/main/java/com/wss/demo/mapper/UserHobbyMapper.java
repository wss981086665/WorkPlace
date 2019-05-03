package com.wss.demo.mapper;

import com.wss.demo.domain.Hobby;
import org.apache.ibatis.annotations.Mapper;

public interface UserHobbyMapper {

    /**
     * 通过id查找hobby
     * @param id
     * @return
     */
    public Hobby findHobbyById(int id);
}