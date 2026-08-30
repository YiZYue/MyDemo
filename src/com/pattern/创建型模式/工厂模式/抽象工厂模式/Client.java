package com.pattern.创建型模式.工厂模式.抽象工厂模式;



public class Client {
    public static void main(String[] args) {
        //创建意大利甜品工厂
        ItalyDessertFactory iFactory =new ItalyDessertFactory();
        Coffee coffee =iFactory.createCoffee();
        Dessert dessert =iFactory.createDessert();

        System.out.println(coffee.getName());
        dessert.show();

    }
}
