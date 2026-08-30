package com.pattern.创建型模式.单例模式.饿汉式.静态成员变量;

public class Client {
    public static void main(String[] args) {
        //创建Singleton类的对象
        Singleton instance = Singleton.getInstance();

        Singleton instance1 =Singleton.getInstance();

        System.out.println(instance1 ==instance);

    }
}
