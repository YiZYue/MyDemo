package com.pattern.行为型模式.命令模式;

import java.util.ArrayList;
import java.util.List;

//调用者：服务员类
public class Waitor {
    //持有多个命令对象
    private List<Command> commands = new ArrayList<Command>();
    public void setCommands(Command cmd){
        //将cmd对象存储到List
        commands.add(cmd);
    }

    //发起命令的方法
    public void orderUp(){
        System.out.println("美女服务员：大厨，新订单来了");
        //遍历List集合
        for(Command command:commands){
            if(command!=null){
                command.execute();
            }
        }
    }
}
