package com.pattern.创建型模式.单例模式.懒汉式.枚举方式;



public class Client {
    public static void main(String[] args) {
       int c = Singleton.I.plus(10,20);
       System.out.println(c);
    }
}
