package com.pattern.行为型模式.备忘录模式.黑箱备忘录;

//发起人角色
public class GameRole {
    private int hp;
    private int atk;
    private int def;

    //初始化内部状态
    public void initState(){
        this.hp = 100;
        this.atk = 100;
        this.def = 100;
    }

    //战斗
    public void fight(){
        this.hp = 0;
        this.atk = 0;
        this.def = 0;
    }

    //保存角色的状态功能
    public Memento saveState(){
        return new RoleStateMemento(hp,atk,def);
    }

    //恢复角色状态
    public void recoverState(Memento memento){
        RoleStateMemento roleStateMemento = (RoleStateMemento) memento;
        //将备忘录对象中存储的状态赋值给当前对象的成员
        this.hp= roleStateMemento.getHp();
        this.atk = roleStateMemento.getAtk();
        this.def= roleStateMemento.getDef();
    }

    //展示内部状态
    public void stateDisplay(){
        System.out.println("角色生命力"+hp);
        System.out.println("角色攻击力"+atk);
        System.out.println("角色防御力"+def);
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAtk() {
        return atk;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }

    public int getDef() {
        return def;
    }

    public void setDef(int def) {
        this.def = def;
    }

    //双接口实现模式
    private class RoleStateMemento implements Memento{
        private int hp;
        private int atk;
        private int def;

        public RoleStateMemento(int hp, int atk, int def) {
            this.hp = hp;
            this.atk = atk;
            this.def = def;
        }

        public RoleStateMemento() {
        }

        public int getHp() {
            return hp;
        }

        public void setHp(int hp) {
            this.hp = hp;
        }

        public int getAtk() {
            return atk;
        }

        public void setAtk(int atk) {
            this.atk = atk;
        }

        public int getDef() {
            return def;
        }

        public void setDef(int def) {
            this.def = def;
        }


    }


}
