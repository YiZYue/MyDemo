package com.pattern.结构型模式.代理模式.动态代理.JDK代理;

//火车站买票流程复杂，所以需要三方代售点卖票进行代理服务
//真实主题类
public class TrainStation implements SellTickets {
    @Override
    public void sell() {
        System.out.println("火车站卖票");
    }
}
