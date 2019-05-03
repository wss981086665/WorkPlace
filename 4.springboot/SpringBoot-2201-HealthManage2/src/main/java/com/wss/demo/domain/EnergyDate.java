package com.wss.demo.domain;

import java.util.Date;

public class EnergyDate {

    private int energy;
    // 用户摄入能量或消耗能量
    private String collectDate;
    // 日期
    public EnergyDate() {
        super();
        // TODO Auto-generated constructor stub
    }
    public EnergyDate(int energy, String collectDate) {
        super();
        this.energy = energy;
        this.collectDate = collectDate;
    }
    public int getEnergy() {
        return energy;
    }
    public void setEnergy(int energy) {
        this.energy = energy;
    }
    public String getCollectDate() {
        return collectDate;
    }
    public void setCollectDate(String collectDate) {
        this.collectDate = collectDate;
    }

    // 重写toString方法
    @Override
    public String toString() {
        return "EnergyDate [energy=" + energy + ", collectDate=" + collectDate + "]";
    }
}