package com.pattern.行为型模式.解释器模式;

public class Client {
    public static void main(String[] args) {
        //创建上下文对象
        Context context = new Context();
        //创建多个变量对象
        Variable a =new Variable("a");
        Variable b =new Variable("b");
        Variable c =new Variable("c");
        Variable d =new Variable("d");

        //将变量存储到环境类中
        context.assign(a,1);
        context.assign(b,2);
        context.assign(c,3);
        context.assign(d,4);

        //获取抽象语法树
        AbstractExpression expression = new Minus(a,new Plus(new Minus(b,c),d));

        //解释/计算抽象语法树
       int ret =  expression.interpret(context);
       System.out.println(expression+"="+ret);
    }
}
