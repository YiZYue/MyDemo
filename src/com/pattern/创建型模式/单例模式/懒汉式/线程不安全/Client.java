package com.pattern.创建型模式.单例模式.懒汉式.线程不安全;

public class Client {
    public static void main(String[] args) {
        Singleton.getInstance().print();
    }
}
