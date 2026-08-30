package com.principle.接口隔离原则.after;

public class Client {
    public static void main(String[] args) {
        HeimaSafetyDoor door =new HeimaSafetyDoor();
        door.antiTheft();
        door.fireProof();
    }
}
