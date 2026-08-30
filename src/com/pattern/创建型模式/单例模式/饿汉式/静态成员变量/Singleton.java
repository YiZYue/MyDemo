package com.pattern.创建型模式.单例模式.饿汉式.静态成员变量;

public class Singleton {
    //私有构造方法
    private Singleton(){

    }

    //本类创建该类对象
    private static  Singleton instance = new Singleton();

    //提供一个公共访问方式，让外界获取该对象
    public static Singleton getInstance(){
        return instance;
    }

}
