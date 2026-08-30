package com.principle.开闭原则;

public class Client {
    public static void main(String[] args){
        SouGouInput input =new SouGouInput();
        DefaultSkin skin = new DefaultSkin();
        input.setSkin(skin);
        input.display();
    }
}
