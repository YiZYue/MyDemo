package com.pattern.行为型模式.访问者模式;

public class Client {
    public static void main(String[] args) {
        //创建Home对象
        Home home = new Home();
        //添加元素到Home中
        home.add(new Dog());
        home.add(new Cat());

        //创建访问者对象
        Person owner = new Owner();
        Someone someone = new Someone();
        home.action(owner);
        someone.feed(new Dog());
    }
}
