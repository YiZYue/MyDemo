package com.pattern.创建型模式.单例模式.懒汉式.线程不安全;

public class Singleton {
    //私有构造方法
    private Singleton(){}

    //创建静态对象
    private static Singleton instance;//只是一个声明，并没有赋值

    //对外提供访问方式
   public static synchronized Singleton getInstance(){
       if(instance == null){
           instance =new Singleton();
       }
       return instance;
   }

    public void print(){
        System.out.println("你好");
    }
}
