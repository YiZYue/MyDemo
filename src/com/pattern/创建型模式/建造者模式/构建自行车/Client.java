package com.pattern.创建型模式.建造者模式.构建自行车;

public class Client {
    public static void main(String[] args) {
        //创建指挥者类
        Director director = new Director(new MobileBuilder());
        //让指挥者指挥组装自行车
        Bike bike =director.construct();


        System.out.println(bike.getFrame());
        System.out.println(bike.getSeat());
    }
}
