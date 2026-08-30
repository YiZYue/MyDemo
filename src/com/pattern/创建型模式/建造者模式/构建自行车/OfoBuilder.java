package com.pattern.创建型模式.建造者模式.构建自行车;

public class OfoBuilder extends Builder{
    @Override
    public void builderFrame() {
        bike.setFrame("铝合金车架");
    }

    @Override
    public void builderSeat() {
        bike.setSeat("橡胶车座");
    }

    @Override
    public Bike craeteBike() {
        return bike;
    }
}
