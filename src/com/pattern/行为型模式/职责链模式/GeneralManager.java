package com.pattern.行为型模式.职责链模式;

//具体处理者
public class GeneralManager extends Handler{
    public GeneralManager(){
        super(Handler.NUM_SEVEN,Handler.NUM_SEVEN);
    }
    @Override
    protected void handlerLeave(LeaveRequest leave) {
        System.out.println(leave.getName()+"请假"+leave.getNum()+"天"+leave.getContent()+"。");
        if(leave.getNum()>NUM_SEVEN){
            System.out.println("总经理不同意");
        }else{
            System.out.println("总经理审批同意");
        }

    }
}
