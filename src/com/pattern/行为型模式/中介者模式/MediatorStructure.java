package com.pattern.行为型模式.中介者模式;

//具体中介者
public class MediatorStructure extends Mediator{
    //聚合房主和租房者（具体同事类）
    private HouseOwner houseOwner;
    public Tenant tenant;


    public HouseOwner getHouseOwner() {
        return houseOwner;
    }

    public void setHouseOwner(HouseOwner houseOwner) {
        this.houseOwner = houseOwner;
    }

    public Tenant getTenant() {
        return tenant;
    }

    public void setTenant(Tenant tenant) {
        this.tenant = tenant;
    }
    @Override
    public void constact(String message, Person person) {
            if(person == houseOwner){
                tenant.getMessage(message);
            }else{
                houseOwner.getMessage(message);
            }
    }
}
