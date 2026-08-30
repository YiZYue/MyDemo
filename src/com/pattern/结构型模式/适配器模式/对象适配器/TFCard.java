package com.pattern.结构型模式.适配器模式.对象适配器;

//适配者类
public interface TFCard {

    //从TF卡中读取数据
    String readTF();
    //从TF卡中写数据
    void writeTF(String msg);
}
