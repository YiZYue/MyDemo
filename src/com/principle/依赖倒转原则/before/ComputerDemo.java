package com.principle.依赖倒转原则.before;

public class ComputerDemo {
    public static void main(String[] args) {
        XiJieHearDisk hearDisk =new XiJieHearDisk();
        IntelCpu cpu =new IntelCpu();
        KingstonMemory memory = new KingstonMemory();

        Computer c =new Computer();

        c.setCpu(cpu);
        c.setHardDisk(hearDisk);
        c.setMemory(memory);

        c.run();

    }
}
//违背了依赖原则:内存条，硬盘，处理器只能是固定品牌的