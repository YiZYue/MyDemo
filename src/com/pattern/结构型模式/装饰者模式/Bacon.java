package com.pattern.结构型模式.装饰者模式;

//具体装饰者
public class Bacon extends Garnish{
    public Bacon(FastFood fastFood){
        super(fastFood,3,"火腿");
    }

    @Override
    public float cast() {
        //计算价格
        return getPrice()+getFastFood().cast();
    }

    @Override
    public String getDesc() {
        return super.getDesc() + getFastFood().getDesc();
    }
}
