package com.principle.依赖倒转原则.after;

public interface HardDisk {
    //存储数据
    public void save(String data);

    //获取数据
    public String get();
}
