package com.pattern.结构型模式.代理模式.静态代理;

//代理类
public class ProxyPoint implements SellTickets{
    //声明火车站类对象
    private TrainStation trainStation = new TrainStation();
    @Override
    public void sell() {
        System.out.println("代售点收取一些服务费用");
        trainStation.sell();
    }
}
