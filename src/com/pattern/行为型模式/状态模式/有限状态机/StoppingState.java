package com.pattern.行为型模式.状态模式.有限状态机;

//具体状态类
public class StoppingState extends LiftState{
    @Override
    public void open() {
        super.context.setLiftState(context.OPENING_STATE);
        super.context.getLiftState().open();
    }

    @Override
    public void close() {
        super.context.setLiftState(context.CLOSING_STATE);
        super.context.getLiftState().close();
    }

    @Override
    public void run() {
        super.context.setLiftState(context.RUNNING_STATE);
        super.context.getLiftState().run();
    }

    @Override
    public void stop() {
      System.out.println("电梯停止了...");
    }
}
