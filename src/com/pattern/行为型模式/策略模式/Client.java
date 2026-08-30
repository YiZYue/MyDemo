package com.pattern.行为型模式.策略模式;

public class Client {
    public static void main(String[] args) {
        SalesMan salesMan = new SalesMan(new StrategyA());
        salesMan.salesManShow();
        System.out.println("=======================");
        salesMan.setStrategy(new StrategyB());
        salesMan.salesManShow();
    }

}
