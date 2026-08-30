package com.pattern.结构型模式.桥接模式;

//抽象化
public abstract class OperatingSystem {
    //声明VideoFile变量
    protected VideoFile videoFile;

    public OperatingSystem(VideoFile videoFile) {
        this.videoFile = videoFile;
    }

    public  abstract void play(String fileName);


}
