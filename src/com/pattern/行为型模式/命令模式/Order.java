package com.pattern.行为型模式.命令模式;

import java.util.HashMap;
import java.util.Map;

//接受者
public class Order {
    //餐桌号码
    private int diningTable;
    //所下的餐品及份数
    private Map<String,Integer> foodDir = new HashMap<String,Integer>();

    public Map<String, Integer> getFoodDir() {
        return foodDir;
    }

    public void setFood(String name,int num) {
        foodDir.put(name,num);
    }

    public int getDiningTable() {
        return diningTable;
    }

    public void setDiningTable(int diningTable) {
        this.diningTable = diningTable;
    }
}
