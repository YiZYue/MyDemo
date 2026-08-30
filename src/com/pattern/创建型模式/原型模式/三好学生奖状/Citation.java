package com.pattern.创建型模式.原型模式.三好学生奖状;



public class Citation implements Cloneable{
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    @Override
    protected Citation clone() throws CloneNotSupportedException {
        return (Citation)super.clone();
    }

    public void show(){
        System.out.println(name+"同学，在2026学年第一学期中表现优秀，被评为三好学生，特发奖状！");
    }
}
