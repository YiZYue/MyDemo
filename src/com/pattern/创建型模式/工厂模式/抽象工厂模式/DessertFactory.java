package com.pattern.创建型模式.工厂模式.抽象工厂模式;



public interface DessertFactory {
    //生产咖啡
    Coffee createCoffee();
    //生存甜品
    Dessert createDessert();
}
