package com.pattern.行为型模式.解释器模式;

//抽象表达式
public abstract class AbstractExpression {
    public abstract int interpret(Context context);
}
