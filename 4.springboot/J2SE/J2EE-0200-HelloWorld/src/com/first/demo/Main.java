package com.first.demo;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Hero sun = new Hero("孙悟空",15,122,100);
        System.out.println("玩家:"+ sun.getName()+"的移动速度是"+sun.getSpeed()+"攻击力是"+sun.getAttack()+"血量是"+sun.getBlood());
        System.out.println("请选择：");
        System.out.println("1、攻击  2、逃跑");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if(a == 1){
            sun.gan();
        }
        else{
            sun.pao();
        }

        Hero niu = new Hero("牛魔王",12,144,100);
        System.out.println("玩家2的名字是:"+niu.getName()+"移动速度是:"+niu.getSpeed()+"攻击力是:"+niu.getAttack()+"血量是:"+niu.getBlood());
        System.out.println("请选择:");
        System.out.println("1、攻击  2、逃跑");
        int b = scanner.nextInt();
        if(b==1){
            niu.gan();
        }
        else if(a==1 && b==2){
            niu.pao();
            if(niu.getSpeed() <  sun.getSpeed()){
                System.out.println("逃跑失败，战斗开始！");
                int c = niu.getBlood() - sun.getAttack();
                int d = sun.getBlood() - niu.getAttack();
                if(c>=d){
                    System.out.println(niu.getName() + "获胜");
                }else{
                    System.out.println(sun.getName() + "获胜");
                }
            }
        }
    }
}

