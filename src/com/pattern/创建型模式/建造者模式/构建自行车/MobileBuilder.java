package com.pattern.创建型模式.建造者模式.构建自行车;

public class MobileBuilder extends Builder{
    @Override
    public void builderFrame() {
        bike.setFrame("碳钎维车架");
    }

    @Override
    public void builderSeat() {
        bike.setSeat("真皮车座");
    }

    @Override
    public Bike craeteBike() {
        return bike;
    }
}
