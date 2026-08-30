package com.principle.合成复用原则;

public class ElectricCar extends Car{

    public ElectricCar(Color color) {
        super(color);
    }

    @Override
    public void move() {
        System.out.println(this.color.Draw()+"的电车正在行驶");
    }
}
