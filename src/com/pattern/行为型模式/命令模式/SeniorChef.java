package com.pattern.行为型模式.命令模式;

//接收者：厨师类
public class SeniorChef {
    //制作食物
    public void makeFood(String name,int num){
        System.out.println(num+"份"+name);
    }


}
