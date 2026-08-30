package com.pattern.行为型模式.访问者模式;

//抽象元素类
public interface Animal {
    //接受访问者访问的功能
    void accept(Person person);
}
