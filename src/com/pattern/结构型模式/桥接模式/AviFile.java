package com.pattern.结构型模式.桥接模式;


//具体实现化
public class AviFile implements VideoFile{
    @Override
    public void decode(String fileName) {
        System.out.println("avi视频文件:"+fileName);
    }
}
