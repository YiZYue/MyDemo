package com.pattern.创建型模式.工厂模式.简单工厂模式.before;

public class Client {
    public static void main(String[] args) {
        CoffeeStore store =new CoffeeStore();
        Coffee coffee =store.orderCoffee("American");
        System.out.println(coffee.getName());
    }
}
