package com.pattern.行为型模式.访问者模式;

//具体访问者
public class Someone implements Person{
    @Override
    public void feed(Cat cat) {
        System.out.println("其他人喂食锚");
    }

    @Override
    public void feed(Dog dog) {
        System.out.println("其他人喂食狗");
    }
}
