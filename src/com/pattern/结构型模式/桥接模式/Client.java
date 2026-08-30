package com.pattern.结构型模式.桥接模式;

public class Client {
    public static void main(String[] args) {
        OperatingSystem mac = new Mac(new AviFile());
        mac.play("战狼3");
    }
}
