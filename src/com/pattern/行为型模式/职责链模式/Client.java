package com.pattern.行为型模式.职责链模式;

public class Client {
    public static void main(String[] args) {
        //创建一个请假条对象
        LeaveRequest leaveRequest = new LeaveRequest("小明",5,"身体不适");

        //创建各级领导对象
        GroupLeader groupLeader = new GroupLeader();
        Manager manager =new Manager();
        GeneralManager generalManager =new GeneralManager();

        //设置处理者链条
        groupLeader.setNextHandler(manager);
        manager.setNextHandler(generalManager);


        //小明提交请假申请:向表头提交
        groupLeader.submit(leaveRequest);
    }
}
