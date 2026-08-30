package com.pattern.行为型模式.中介者模式;

public class Client {
    public static void main(String[] args) {
        //创建中介者对象
        MediatorStructure mediator =new MediatorStructure();
        //创建同事类对象
        Tenant tenant = new Tenant("李四",mediator);
        HouseOwner houseOwner = new HouseOwner("张三",mediator);

        //中介者要知道具体的同事类
        mediator.setTenant(tenant);
        mediator.setHouseOwner(houseOwner);

        tenant.constact("我要租三室的房子");
        houseOwner.constact("我要租三室的房子要租吗");

    }
}
