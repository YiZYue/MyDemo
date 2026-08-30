package com.pattern.行为型模式.备忘录模式.黑箱备忘录;



//备忘录管理对象
public class RoleStateCaretaker {
    //聚合备忘录角色
    private Memento memento;

    public Memento getMemento() {
        return memento;
    }

    public void setMemento(Memento memento) {
        this.memento = memento;
    }
}
