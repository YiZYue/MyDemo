//设计一个Coffee类，包含子类，CoffeeStore类用于使用Coffee
package com.pattern.创建型模式.工厂模式.简单工厂模式.before;

public abstract class Coffee {
    public abstract String getName();
    public void addSugar(){
        System.out.println("加糖");
    }

    public void addMilk(){
        System.out.println("加奶");
    }



}
