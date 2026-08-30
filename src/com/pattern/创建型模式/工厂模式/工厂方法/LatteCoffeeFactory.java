package com.pattern.创建型模式.工厂模式.工厂方法;

//拿铁咖啡工厂，专门用来生产拿铁咖啡
public class LatteCoffeeFactory implements CoffeeFactory{
    @Override
    public Coffee creatCoffee() {
        return new LatteCoffee();
    }
}
