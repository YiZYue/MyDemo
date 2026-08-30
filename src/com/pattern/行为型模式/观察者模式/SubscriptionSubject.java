package com.pattern.行为型模式.观察者模式;

import java.util.ArrayList;
import java.util.List;

//具体被观察者
public class SubscriptionSubject implements Subject{
    //定义一个聚合，用于存储多个观察者对象
    private List<Observer> weixinUserList = new ArrayList<Observer>();

    @Override
    public void attach(Observer observer) {
        weixinUserList.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        weixinUserList.remove(observer);
    }

    @Override
    public void notify(String message) {
        //遍历集合
        for(Observer observer:weixinUserList){
            //调用观察者中的Update方法
            observer.Update(message);
        }
    }
}
