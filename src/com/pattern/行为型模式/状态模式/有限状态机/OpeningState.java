package com.pattern.行为型模式.状态模式.有限状态机;

//具体状态类
public class OpeningState extends LiftState{
    //当前状态要执行的方法
    @Override
    public void open() {
        System.out.println("电梯开启...");
    }

    @Override
    public void close() {
        //修改状态
        super.context.setLiftState(context.CLOSING_STATE);
        //调用当前状态中的context中的close方法
        super.context.getLiftState().close();
    }

    @Override
    public void run() {

    }

    @Override
    public void stop() {

    }
}
