package com.pattern.创建型模式.建造者模式.重构多参数传递;

public class Client {
    public static void main(String[] args) {
        //创建手机对象 通过构建者对象获取手机对象
        Phone phone =new Phone.Builder()
                .cpu("Intel")
                .screen("三星屏幕")
                .memory("金士顿内存条")
                .mainboard("华硕")
                .build();

        System.out.println(phone);
    }
}
