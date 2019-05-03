package com.wss.demo.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.wss.demo.domain.Food;
import com.wss.demo.domain.PaginationObject;
import com.wss.demo.mapper.FoodMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {


    // 自动注入mapper
    @Autowired
    private FoodMapper foodMapper;

    /**
     * 查询食物
     * @param id
     * @return
     */
    public Food getFoodById(int id) {
        Food food = foodMapper.getById(id);
        return food;
    }

    /**
     * 创建食物
     * @param food
     * @return
     */
    public int insertFood(Food food) {
        int modifyId = foodMapper.insert(food);
        return modifyId;
    }

    /**
     * 分页查询食物
     * @param pageNum, pageSize
     * @return
     */
    public PaginationObject getAllFood(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Food> foods = foodMapper.getAll();
        PageInfo<Food> appsPageInfo = new PageInfo<>(foods);
        long total = appsPageInfo.getTotal();
        PaginationObject paginationObject = new PaginationObject(foods, pageNum, pageSize, total);
        return paginationObject;
    }

    /**
     * 更新食物
     * @param food
     * @return
     */
    public int updateFood(Food food) {
        int modifyId = foodMapper.update(food);
        return modifyId;
    }

    /**
     * 删除食物
     * @param id
     * @return
     */
    public int deleteFood(int id) {
        int modifyId = foodMapper.delete(id);
        return modifyId;
    }
}
