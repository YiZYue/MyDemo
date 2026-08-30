package com.pattern.结构型模式.适配器模式.类适配器;

public class Client {
    public static void main(String[] args) {
        //创建计算机对象
        Computer computer = new Computer();
        //读取SD卡中的数据
        String msg =  computer.readSD(new SDCardImpl());
        System.out.println(msg);

        System.out.println("=================================");
        //使用该电脑读取TF卡中数据
        //定义适配器类
        String msg1 =computer.readSD(new SDAdapterTF());
        System.out.println(msg1);
    }
}
