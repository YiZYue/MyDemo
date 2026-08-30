package com.pattern.行为型模式.访问者模式;

//具体元素类
public class Cat implements Animal{
    @Override
    public void accept(Person person) {
        person.feed(this);
        System.out.println("好好吃，喵喵喵。。。");
    }
}
