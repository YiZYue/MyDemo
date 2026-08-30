package com.principle.依赖倒转原则.after;

public class AMDCpu implements Cpu{
    @Override
    public void run() {
        System.out.println("使用AMD处理器");
    }
}
