package com.pattern.行为型模式.模板方法模式;

public class Client {
    public static void main(String[] args) {
        //创建包菜对象
        AbstractClass BaiCai =new ConcreteClass_BaoCai();
        //调用炒菜方法
        BaiCai.cookProcess();
    }
}
