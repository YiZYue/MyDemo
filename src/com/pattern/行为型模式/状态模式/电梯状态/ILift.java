package com.pattern.行为型模式.状态模式.电梯状态;

public interface ILift {
    //定义4个电梯状态的常量
     int OPENING_STATE =1;
     int CLOSING_STATE =2;
     int RUNNING_STATE =3;
     int STOPPING_STATE =4;

     //设置电梯状态的功能
     void setState(int state);

     //电梯的操作功能
     void open();

     void close();

     void run();

     void stop();

}
