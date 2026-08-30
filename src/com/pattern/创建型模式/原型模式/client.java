package com.pattern.创建型模式.原型模式;

//访问类
public class client {
    public static void main(String[] args) throws CloneNotSupportedException {
        //创建一个原型类对象
        RealizeType realizeType = new RealizeType();
        //调用RealizeType类中的clone()进行对象的克隆
        RealizeType clone =realizeType.clone();

        System.out.println("原型对象克隆出来的对象是否是同一个对象？"+(realizeType == clone));
    }
}
