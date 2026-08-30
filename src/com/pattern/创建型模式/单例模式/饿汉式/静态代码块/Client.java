package com.pattern.创建型模式.单例模式.饿汉式.静态代码块;

public class Client {
    public static void main(String[] args) {
        Singleton.getInstance().print();
    }
}
