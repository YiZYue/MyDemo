package com.pattern.行为型模式.职责链模式;

//具体处理者
public class Manager extends Handler{
    public Manager(){
        super(Handler.NUM_ONE,Handler.NUM_THREE);
    }
    @Override
    protected void handlerLeave(LeaveRequest leave) {
        System.out.println(leave.getName()+"请假"+leave.getNum()+"天"+leave.getContent()+"。");
        if(leave.getNum()>NUM_THREE){
            System.out.println("部门经理无法同意，交由上级领导");
        }else{
            System.out.println("部门经理审批同意");
        }
    }
}
