package com.pattern.结构型模式.装饰者模式;

//具体构件:炒饭
public class FiredRice extends FastFood{
    //给父类中的两个私有变量赋值
    public FiredRice(){
        super(10,"炒饭");
    }
    @Override
    public float cast() {
        return getPrice();
    }
}
