package com.pattern.结构型模式.装饰者模式;

//具体构件:炒面
public class FiredNoodle extends FastFood{
    //给父类中的两个私有变量赋值
    public FiredNoodle(){
        super(12,"炒面");
    }
    @Override
    public float cast() {
        return getPrice();
    }
}
