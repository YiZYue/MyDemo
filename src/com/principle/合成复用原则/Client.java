package com.principle.合成复用原则;

public class Client {
    public static void main(String[] args) {
        Car car1 = new PetrolCar(new Red());
        car1.move();
        Car car2 = new ElectricCar(new White());
        car2.move();


    }
}
