package com.first.demo;

public class Hero {

    private String name;
    private int speed;
    private int blood;
    private int attack;

    public Hero(String name, int speed, int blood, int attack){
        this.name = name;
        this.speed = speed;
        this.blood = blood;
        this.attack = attack;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }
    public int getBlood() { return blood; }
    public void setBlood(int blood) { this.blood = blood; }
    public int getAttack() { return attack; }
    public void setAttack(int attack) { this.attack = attack; }

    public void gan()
    {
        System.out.println("我是"+this.getName()+"我的移动速度是"+this.getSpeed()+"我的血量是"+this.getBlood()+"我的攻击力是："+this.getAttack());
        System.out.println("我要和你单挑！");
    }
    public void pao(){
        System.out.println("我选择逃跑");
    }

}
