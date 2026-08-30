package com.pattern.结构型模式.组合模式;
import java.util.ArrayList;
import java.util.List;

//树枝节点:菜单类
public class Menu extends MenuComponent{
    //菜单可以有多个子菜单或者子菜单项
    private List<MenuComponent> menuComponentList =new ArrayList<MenuComponent>();

    //构造方法
    public Menu(String name,int level){
        this.level =level;
        this.name =name;
    }

    @Override
    public void add(MenuComponent menuComponent) {
       menuComponentList.add(menuComponent);
    }

    @Override
    public MenuComponent getChild(int index) {
        return menuComponentList.get(index);
    }

    @Override
    public void remove(MenuComponent menuComponent) {
        menuComponentList.remove(menuComponent);
    }

    @Override
    public void print() {
        for(int i=0;i<level;i++){
            System.out.println("--");
        }
        //先打印菜单名称
        System.out.println(name);
        //打印子菜单或子菜单名称
        for(MenuComponent component : menuComponentList){
            component.print();
        }
    }
}
