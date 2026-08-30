package com.pattern.创建型模式.单例模式.懒汉式.静态内部类;

public class Singleton {
    private Singleton(){}

    //定义一个静态内部类
    private static  class SingletonHolder{
        //在静态类内部声明并初始化外部类的对象
        private static final Singleton INSTANCE =new Singleton();
    }
    //提供公共的访问方式
    public static Singleton getInstance(){
        return SingletonHolder.INSTANCE;
    }
}
