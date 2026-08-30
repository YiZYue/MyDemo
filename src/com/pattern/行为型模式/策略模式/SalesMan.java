package com.pattern.行为型模式.策略模式;

//环境类

public class SalesMan {
    //聚合策略类
    private Strategy strategy;
    public SalesMan(Strategy strategy){
        this.strategy =strategy;
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    //促销活动展示给客户
    public void salesManShow(){
        strategy.Show();
    }
}
