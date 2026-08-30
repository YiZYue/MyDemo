package com.pattern.创建型模式.工厂模式.工厂方法;

public class CoffeeStore {

    private CoffeeFactory factory;

    public void setFactory(CoffeeFactory factory){
        this.factory = factory;
    }
    public Coffee orderCoffee(){
         Coffee coffee = factory.creatCoffee();
         coffee.addMilk();
         coffee.addSugar();
         return coffee;

    }
}
