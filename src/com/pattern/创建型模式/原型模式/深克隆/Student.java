package com.pattern.创建型模式.原型模式.深克隆;

import java.io.Serializable;

public class Student implements Serializable {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString(){
        return "Student{"+"name'"+name+'\''+'}';
    }
}
