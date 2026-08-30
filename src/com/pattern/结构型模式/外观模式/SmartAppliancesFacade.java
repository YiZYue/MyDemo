package com.pattern.结构型模式.外观模式;

//外观类:提供统一对外访问接口
public class SmartAppliancesFacade {
    //聚合
    private Light light;
    private TV tv;
    private AirCondition airCondition;

    public SmartAppliancesFacade() {
        light = new Light();
        tv = new TV();
        airCondition = new AirCondition();
    }

    //通过语音控制
    public void say(String message){
        if(message.contains("打开")){
            on();
        } else if (message.contains("关闭")) {
            off();
        }else {
            System.out.println("老子听求不懂");
        }
    }

    //开启和关闭都不允许外界访问，只进行内部调用
    private void on(){
        light.on();
        tv.on();
        airCondition.on();
    }
    private  void off(){
        light.off();
        tv.off();
        airCondition.off();
    }
}
