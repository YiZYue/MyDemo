package com.pattern.行为型模式.职责链模式;

//具体处理者
public class GroupLeader extends Handler{
    public GroupLeader(){
        super(0,Handler.NUM_ONE);
    }
    @Override
    protected void handlerLeave(LeaveRequest leave) {
        System.out.println(leave.getName()+"请假"+leave.getNum()+"天"+leave.getContent()+"。");
        if(leave.getNum()>NUM_ONE){
            System.out.println("小组长审批无法同意，交由上级领导");
        }else{
            System.out.println("小组长审批同意");
        }
    }
}
