package com.pattern.结构型模式.装饰者模式;

//抽象构件:快餐类
public abstract class FastFood {
    private float price;//价格
    private String Desc;//描述

    public FastFood(float price, String desc) {
        this.price = price;
        Desc = desc;
    }

    public FastFood() {

    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getDesc() {
        return Desc;
    }

    public void setDesc(String desc) {
        Desc = desc;
    }

    public abstract  float cast();
}
