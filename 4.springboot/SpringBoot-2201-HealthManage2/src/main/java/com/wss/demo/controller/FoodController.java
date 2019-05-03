package com.wss.demo.controller;

import com.wss.demo.domain.Food;
import com.wss.demo.domain.PaginationObject;
import com.wss.demo.domain.ResultObject;
import com.wss.demo.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

// 标识controller，返回json数据，URL前缀/api/v1/food
@RestController
@RequestMapping("api/v1/food")
public class FoodController {

    // 自动注入service
    @Autowired
    private FoodService foodService;

    /**
     * 查询食物
     * @param id
     * @return
     */
    @GetMapping("get")
    public ResultObject getFoodById(@RequestParam int id) {
        Food food = foodService.getFoodById(id);
        ResultObject resultObject = new ResultObject(200, "success", food);
        return resultObject;
    }

    /**
     * 新建食物
     * @param food
     * @return
     */
    @PostMapping("add")
    public ResultObject insertFood(@RequestBody Food food) {
        int modifyId = foodService.insertFood(food);
        Map<String, Integer> map = new HashMap<>();
        map.put("modifyId", modifyId);
        ResultObject resultObject = new ResultObject(200, "success", map);
        return resultObject;
    }

    /**
     * 分页查询食物
     * @param pageNum, pageSize
     * @return
     */
    @GetMapping("list")
    public ResultObject getAllFood(@RequestParam int pageNum, @RequestParam int pageSize) {
        PaginationObject paginationObj = foodService.getAllFood(pageNum, pageSize);
        ResultObject resultObject = new ResultObject(200, "success", paginationObj);

        return resultObject;
    }

    /**
     * 删除食物
     * @param id
     * @return
     */
    @DeleteMapping("delete")
    public ResultObject deleteFood(@RequestParam int id) {
        int modifyId = foodService.deleteFood(id);
        Map<String, Integer> map = new HashMap<>();
        map.put("modifyId", modifyId);
        ResultObject resultObject = new ResultObject(200, "success", map);
        return resultObject;
    }

    /**
     * 更新食物
     * @param food
     * @return
     */
    @PutMapping("edit")
    public ResultObject updateFood(@RequestBody Food food) {
        int modifyId = foodService.updateFood(food);
        Map<String, Integer> map = new HashMap<>();
        map.put("modifyId", modifyId);
        ResultObject resultObject = new ResultObject(200, "success", map);
        return resultObject;
    }
}