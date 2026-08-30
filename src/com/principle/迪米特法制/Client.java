package com.principle.迪米特法制;

public class Client {
    public static void main(String[] args) {
        Agent agent =new Agent();
        Star star =new Star("林清霞");
        agent.setStar(star);
        Fans fans =new Fans("李四");
        agent.setFans(fans);
        Company company =new Company("黑马媒体公司");
        agent.setCompany(company);


        agent.meeting();
        agent.business();
    }


}
