package com.pattern.创建型模式.建造者模式.构建自行车;

//具体的产品
public class Bike {

    private String seat;

    private String Frame;

    public String getSeat() {
        return seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

    public String getFrame() {
        return Frame;
    }

    public void setFrame(String frame) {
        Frame = frame;
    }
}
