package com.principle.依赖倒转原则.after;

public class ComputerDemo {
    public static void main(String[] args) {
        //父类指针指向子类对象:依赖抽象创建实例
        HardDisk hardDisk =new XiJieHearDisk();

        Cpu cpu1 = new IntelCpu();
        Cpu cpu2 =new AMDCpu();

        Memory memory =new KingstonMemory();
        Computer c =new Computer();

        //组装计算机
        c.setCpu(cpu2);
        c.setHardDisk(hardDisk);
        c.setMemory(memory);

        c.run();
    }
}
//当组件需要修改时，直接新建一个不同类型的组件让其继承抽象共性实现，然后用父类引用指向子类对象的方式实例化