package com.pattern.创建型模式.建造者模式.构建自行车;

//抽象建造者
public abstract class Builder {

    //声明Bike类型的变量并赋值
    protected Bike bike = new Bike();

    public abstract void builderFrame();

    public  abstract  void builderSeat();

    //构建自行车的方法
    public abstract Bike craeteBike();
}
