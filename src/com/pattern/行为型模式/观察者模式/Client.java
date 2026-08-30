package com.pattern.行为型模式.观察者模式;

public class Client {
    public static void main(String[] args) {
        //创建发布者对象
        SubscriptionSubject subject = new SubscriptionSubject();

        //创建订阅者对象
        subject.attach(new WeiXinUser("孙悟空"));
        subject.attach(new WeiXinUser("猪悟能"));
        subject.attach(new WeiXinUser("沙悟净"));

        //公众号更新，发出消息给观察者
        subject.notify("师傅被妖怪捉去了");

    }
}
