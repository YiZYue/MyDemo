package com.pattern.创建型模式.原型模式.深克隆;

import java.io.Serializable;

public class Citation implements Cloneable, Serializable {
//    private String name;
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }

    private Student stu;

    public Student getStu() {
        return stu;
    }

    public void setStu(Student stu) {
        this.stu = stu;
    }

    @Override
    protected Citation clone() throws CloneNotSupportedException {
        return (Citation)super.clone();
    }

    public void show(){
        System.out.println(stu.getName()+"同学，在2026学年第一学期中表现优秀，被评为三好学生，特发奖状！");
    }
}
