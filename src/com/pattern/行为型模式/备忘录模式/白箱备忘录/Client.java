package com.pattern.行为型模式.备忘录模式.白箱备忘录;

public class Client {
    public static void main(String[] args) {
        System.out.println("决斗前");
        //创建发起人对象
        GameRole gameRole =new GameRole();
        gameRole.initState();//初始状态操作
        gameRole.stateDisplay();

        //将该游戏状态进行备份
        //创建管理者对象
        RoleStateCaretaker roleStateCaretaker =new RoleStateCaretaker();
        roleStateCaretaker.setRoleStateMemento(gameRole.saveState());

        System.out.println("决斗后");
        //损耗严重
        gameRole.fight();
        gameRole.stateDisplay();
        System.out.println("恢复之前状态");
        gameRole.recoverState(roleStateCaretaker.getRoleStateMemento());
        gameRole.stateDisplay();
    }
}
