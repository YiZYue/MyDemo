package com.principle.依赖倒转原则.after;

public class XiJieHearDisk implements HardDisk {

    //存储数据的方法
    public void save(String data){
        System.out.println("使用希捷硬盘存储数据:"+data);
    }

    //获取数据的方法
    public String get(){
        System.out.println("使用希捷硬盘取数据");
        return "数据";
    }
}
