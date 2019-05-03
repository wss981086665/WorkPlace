package com.wss.demo.domain;

import java.util.Date;
import java.util.List;

public class UserEverydaySportSituation {

    // 用户id
    private int userId;
    // 用户运动日期
    private String collectDate;
    // 该日总消耗能量
    private int sumConsumeEnergy;
    // 该日用户各项运动详情
    private List<UserSportHistory> userSportHistories;

    public UserEverydaySportSituation() {
        super();
        // TODO Auto-generated constructor stub
    }

    public UserEverydaySportSituation(int userId, String collectDate, int sumConsumeEnergy,
                                      List<UserSportHistory> userSportHistories) {
        super();
        this.userId = userId;
        this.collectDate = collectDate;
        this.sumConsumeEnergy = sumConsumeEnergy;
        this.userSportHistories = userSportHistories;
    }

    // 属性setter、getter方法
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getCollectDate() {
        return collectDate;
    }

    public void setCollectDate(String collectDate) {
        this.collectDate = collectDate;
    }

    public int getSumConsumeEnergy() {
        return sumConsumeEnergy;
    }

    public void setSumConsumeEnergy(int sumConsumeEnergy) {
        this.sumConsumeEnergy = sumConsumeEnergy;
    }

    public List<UserSportHistory> getUserSportHistories() {
        return userSportHistories;
    }

    public void setUserSportHistories(List<UserSportHistory> userSportHistories) {
        this.userSportHistories = userSportHistories;
    }

    // 重写toString方法
    @Override
    public String toString() {
        return "UserEverydaySportSituation [userId=" + userId + ", collectDate=" + collectDate + ", sumConsumeEnergy=" + sumConsumeEnergy + ", userSportHistories=" + userSportHistories + "]";
    }
}