package com.pattern.行为型模式.策略模式;

//具体策略类:封装算法
public class StrategyB implements Strategy{
    @Override
    public void Show() {
        System.out.println("买200送100");
    }
}
