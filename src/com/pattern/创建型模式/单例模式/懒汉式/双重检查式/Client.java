package com.pattern.创建型模式.单例模式.懒汉式.双重检查式;

public class Client {
    public static void main(String[] args) {
        Singleton instance = Singleton.getInstance();
        Singleton instance1 =Singleton.getInstance();
        System.out.println(instance1 ==instance);
    }
}
