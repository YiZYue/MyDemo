package com.pattern.结构型模式.适配器模式.对象适配器;

//目标类
public class SDCardImpl implements SDCard {
    @Override
    public String readSD() {
        String msg ="SDCard read msg:Hello World SDCard";
        return msg;
    }

    @Override
    public void writeSD(String msg) {
        System.out.println("SDCard write msg:"+msg);
    }
}
