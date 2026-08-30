package com.pattern.创建型模式.单例模式.懒汉式.双重检查式;

public class Singleton {
    private Singleton(){}

    //使用volatile关键字以防多线程下可能出现空指针的情况
    private static volatile Singleton  instance;

    public static Singleton getInstance(){
        //如果不为空就返回，为空则先持有锁再进行判断
        if(instance==null){
            synchronized (Singleton.class){
                if(instance==null){
                    instance =new Singleton();
                }
            }
        }

        return instance;
    }
}
