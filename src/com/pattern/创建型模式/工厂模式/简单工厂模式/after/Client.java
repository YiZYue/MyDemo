package com.pattern.创建型模式.工厂模式.简单工厂模式.after;

public class Client {
    public static void main(String[] args) {
        CoffeeStore store =new CoffeeStore();
        Coffee coffee =store.orderCoffee("Latte");
        System.out.println(coffee.getName());
    }
}
