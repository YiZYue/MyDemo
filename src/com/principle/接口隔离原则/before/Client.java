package com.principle.接口隔离原则.before;

public class Client {
    public static void main(String[] args) {
        HeimaSafetyDoor door =new HeimaSafetyDoor();
        door.antiTheft();
        door.fireProof();
        door.waterProof();
    }
}
