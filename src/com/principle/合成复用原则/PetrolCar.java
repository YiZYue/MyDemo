package com.principle.合成复用原则;

public class PetrolCar extends Car {

    public PetrolCar(Color color) {
        super(color);
    }

    @Override
    public void move() {
        System.out.println(this.color.Draw()+"的汽油车正在行驶");
    }
}
