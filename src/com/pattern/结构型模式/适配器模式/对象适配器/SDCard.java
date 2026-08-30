package com.pattern.结构型模式.适配器模式.对象适配器;

//目标接口
public interface SDCard {

    //从SD卡中读取数据
    String readSD();

    //在SD卡中写数据
    void writeSD(String msg);

}
