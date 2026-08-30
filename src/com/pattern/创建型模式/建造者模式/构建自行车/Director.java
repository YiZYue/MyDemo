package com.pattern.创建型模式.建造者模式.构建自行车;

//指挥者类
public class Director {
    //声明Builder类型的对象
    private Builder builder;

    //在创建这个对象时就赋值
    public Director(Builder builder){
        this.builder =builder;
    }

    //组装自行车的功能
    public Bike construct(){
        builder.builderFrame();
        builder.builderSeat();
        return builder.craeteBike();
    }
}
