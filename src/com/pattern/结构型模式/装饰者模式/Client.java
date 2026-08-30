package com.pattern.结构型模式.装饰者模式;

public class Client {
    public static void main(String[] args) {
        FastFood firedRice = new FiredRice();
        System.out.println(firedRice.getDesc()+" "+firedRice.cast()+"元");
        System.out.println("===============================");

        //在上面的炒饭中加一个鸡蛋
        firedRice = new Egg(firedRice);
        System.out.println(firedRice.getDesc()+" "+firedRice.cast()+"元");
        System.out.println("===============================");
        FastFood firedNoddle = new FiredNoodle();
        System.out.println(firedNoddle.getDesc()+" "+firedNoddle.cast()+"元");
        System.out.println("===============================");

        //在上面的炒饭中加一个鸡蛋
        firedNoddle = new Bacon(firedNoddle);
        System.out.println(firedNoddle.getDesc()+" "+firedNoddle.cast()+"元");
    }
}
