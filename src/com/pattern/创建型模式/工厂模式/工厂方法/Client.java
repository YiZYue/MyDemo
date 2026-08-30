package com.pattern.创建型模式.工厂模式.工厂方法;

//优点：用户只需知道具体工厂名称就可以创建对应的产品，无需知道其创建过程
//缺点：需要同时知道具体产品类和具体工厂类，增加系统复杂度

public class Client {
    public static void main(String[] args) {
        //创建咖啡店对象
        CoffeeStore store =new CoffeeStore();
        //创建美式咖啡工厂对象
        CoffeeFactory factory = new AmericanCoffeeFactory();
        store.setFactory(factory);

        //点咖啡
        Coffee coffee=store.orderCoffee();
        System.out.println(coffee.getName());

    }
}
