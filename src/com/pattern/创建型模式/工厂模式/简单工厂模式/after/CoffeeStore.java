package com.pattern.创建型模式.工厂模式.简单工厂模式.after;

public class CoffeeStore {
    public Coffee orderCoffee(String type){

//         SimpleCoffeeFactory factory =new SimpleCoffeeFactory();
//         Coffee coffee =factory.creatCoffee(type);
         Coffee coffee = SimpleCoffeeFactory.creatCoffee(type);//静态工厂模式
         coffee.addSugar();
         coffee.addMilk();
         return coffee;

    }


}
