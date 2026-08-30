//用不同的硬盘，处理器，内存条组装电脑
package com.principle.依赖倒转原则.before;

public class Computer {
    private XiJieHearDisk hardDisk;
    private IntelCpu cpu;
    private KingstonMemory memory;

    public XiJieHearDisk getHardDisk() {
        return hardDisk;
    }

    public void setHardDisk(XiJieHearDisk hardDisk) {
        this.hardDisk = hardDisk;
    }

    public IntelCpu getCpu() {
        return cpu;
    }

    public void setCpu(IntelCpu cpu) {
        this.cpu = cpu;
    }

    public KingstonMemory getMemory() {
        return memory;
    }

    public void setMemory(KingstonMemory memory) {
        this.memory = memory;
    }
    public void run(){
        System.out.println("运行计算机");
        String data =hardDisk.get();
        System.out.println("从硬盘上获取的数据是:"+data);
        cpu.run();
        memory.save();
    }
}
