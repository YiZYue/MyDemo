package com.pattern.行为型模式.模板方法模式;

public abstract class AbstractClass {
    //模板方法定义:不能被子类重写
    //完成一件事的执行顺序
    public final void cookProcess(){
        pourOil();
        heatOil();
        pourVegetable();
        pourSauce();
        fry();
    }

    public void pourOil(){
        System.out.println("倒油");
    }
    public void heatOil(){
        System.out.println("热油");
    }
    public abstract void pourVegetable();

    public abstract void pourSauce();

    public void fry(){
        System.out.println("炒");
    }
}
