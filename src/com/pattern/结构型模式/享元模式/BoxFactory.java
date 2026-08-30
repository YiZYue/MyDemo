package com.pattern.结构型模式.享元模式;

import java.util.HashMap;

//享元工厂类
public class BoxFactory {

    private HashMap<String,AbstractBox> map;

    //在构造方法中进行初始化
    private BoxFactory(){
        map =new HashMap<String,AbstractBox>();
        map.put("I",new IBox());
        map.put("L",new LBox());
        map.put("O",new OBox());
    }
    //提供一个方法获取该工厂类对象

    //将工厂设计为单例
    public static BoxFactory getInstance(){
        return factory;
    }

    private static BoxFactory factory = new BoxFactory();

    //根据名称获取图形对象
    public AbstractBox getShape(String name){
        return map.get(name);
    }
}
