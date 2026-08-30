package com.pattern.结构型模式.外观模式;

public class Client {
    public static void main(String[] args) {
        //创建智能音响控制
        SmartAppliancesFacade smartAppliancesFacade =new SmartAppliancesFacade();
        smartAppliancesFacade.say("打开家电");
        smartAppliancesFacade.say("关闭家电");
        smartAppliancesFacade.say("开启家电");
    }
}
