package com.pattern.结构型模式.适配器模式.对象适配器;

//适配者类
public class TFCardImpl implements TFCard {
    @Override
    public String readTF() {
        String msg ="TFCard read msg:Hello World TFCard";
        return msg;
    }

    @Override
    public void writeTF(String msg) {
        System.out.println("TFCard write msg:"+msg);
    }
}
