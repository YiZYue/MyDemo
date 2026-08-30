package com.pattern.行为型模式.观察者模式;

//具体观察者
public class WeiXinUser implements Observer{
    private String name;

    public WeiXinUser(String name) {
        this.name = name;
    }

    public void Update(String message){
        System.out.println(name+"-"+message);
    }
}
