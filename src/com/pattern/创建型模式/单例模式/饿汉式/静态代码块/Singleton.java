package com.pattern.创建型模式.单例模式.饿汉式.静态代码块;

//static 会一直存在于静态变量区，必然造成一些内存浪费
public class Singleton {
    private Singleton(){}

    private static Singleton instance;

    static {
        instance =new Singleton();
    }

    public static Singleton getInstance(){
        return instance;
    }

    public void print(){
        System.out.println("你好");
    }
}
