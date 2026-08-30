package com.pattern.行为型模式.访问者模式;

//抽象访问者
public interface Person {
    //实现方法与元素个数对应,且参数就是元素名:所以提供两个feed方法
    void feed(Cat cat);
    void feed(Dog dog);
}
