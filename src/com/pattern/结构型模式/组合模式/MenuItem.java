package com.pattern.结构型模式.组合模式;

//叶子节点:菜单项类
public class MenuItem extends MenuComponent{

    public MenuItem(String name,int level){
        this.name =name;
        this.level =level;
    }
    @Override
    public void print() {
        for(int i=0;i<level;i++){
            System.out.print("--");
        }
        //打印菜单项的名称
        System.out.println(name);
    }
}
