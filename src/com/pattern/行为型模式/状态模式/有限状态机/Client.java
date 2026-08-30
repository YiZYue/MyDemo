package com.pattern.行为型模式.状态模式.有限状态机;

public class Client {
    public static void main(String[] args) {
        Context context= new Context();
        context.setLiftState(new OpeningState());

        context.open();
        context.close();
        context.run();
        context.stop();
    }
}
