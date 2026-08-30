package com.pattern.行为型模式.观察者模式;

//抽象主题（被观察者）
public interface Subject {
    //添加观察者/订阅者对象
    void attach(Observer observer);

    //删除观察者对象
    void detach(Observer observer);

    //通知观察者更新消息
    void notify(String message);
}
