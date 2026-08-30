package com.pattern.创建型模式.工厂模式.简单工厂模式.after;



public  class SimpleCoffeeFactory {
    public static Coffee creatCoffee(String type){
        Coffee coffee =null;
        if("American".equals(type)){
            coffee =new AmericanCoffee();
        } else if ("Latte".equals(type)) {
            coffee =new LatteCoffee();

        }else {
            throw new RuntimeException("对不起，没有此类型");
        }
        return coffee;
    }
}
