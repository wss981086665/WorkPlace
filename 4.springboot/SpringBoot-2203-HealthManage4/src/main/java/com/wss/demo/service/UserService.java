package com.wss.demo.service;

import com.wss.demo.dao.UserMapper;
import com.wss.demo.domain.ResultObject;
import com.wss.demo.domain.User;
import com.wss.demo.util.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class UserService {

    // 自动注入mapper
    @Autowired
    private UserMapper userMapper;

    // 自动注入redisUtil
    @Autowired
    private RedisUtil redisUtil;

    /**
     * 登录
     * @param user
     * @return
     */
    public ResultObject login(User user) {
        ResultObject resultObject = new ResultObject();

        // 查询用户账号、密码是否正确
        User fullUser = userMapper.select(user);
        // 不正确直接返回
        if (fullUser == null) {
            resultObject.setCode(-1);
            resultObject.setMsg("name or password error");
            return resultObject;
        }

        // 生成随机token
        String token = UUID.randomUUID().toString();
        int interval = 60 * 5;

        // 将用户的token作为key, 用户信息作为value
        redisUtil.set(token, fullUser, interval);
        // 防止同一个账号多人登录
        redisUtil.set(Integer.toString(fullUser.getId()), token, interval);

        resultObject.setCode(1);
        resultObject.setMsg("login success");
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);

        fullUser.setPassword(null);
        map.put("user", fullUser);
        resultObject.setResult(map);

        return resultObject;
    }

    /**
     * 注销
     * @param token
     * @return
     */
    public ResultObject logout(String token) {
        User user = (User)redisUtil.get(token);
        redisUtil.del(Integer.toString(user.getId()));
        redisUtil.del(token);
        return new ResultObject(1, "success", null);
    }

}
