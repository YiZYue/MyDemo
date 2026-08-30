package com.pattern.行为型模式.状态模式.有限状态机;

//抽象状态类
public abstract class LiftState {
    //声明一个环境角色类变量
    protected Context context;

    public void setContext(Context context) {
        this.context = context;
    }


    //电梯四个状态的操作
    public abstract void open();
    public abstract void close();
    public abstract void run();
    public abstract void stop();
}
