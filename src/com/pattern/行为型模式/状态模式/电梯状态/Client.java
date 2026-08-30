package com.pattern.行为型模式.状态模式.电梯状态;

public class Client {
    public static void main(String[] args) {
        //创建电梯对象
        Lift lift =new Lift();
        //设置电梯的当前状态
        lift.setState(ILift.OPENING_STATE);

        //打开
        lift.open();
        lift.close();
        lift.run();
        lift.run();
        lift.stop();
    }
}
