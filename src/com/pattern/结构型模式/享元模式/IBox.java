package com.pattern.结构型模式.享元模式;

//具体享元角色
public class IBox extends AbstractBox{
    @Override
    public String getShape() {
        return "I";
    }
}
