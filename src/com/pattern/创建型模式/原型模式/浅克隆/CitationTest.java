package com.pattern.创建型模式.原型模式.浅克隆;

public class CitationTest {
    public static void main(String[] args) throws CloneNotSupportedException {
        //创建原型对象
        Citation citation =new Citation();
        Student stu =new Student();
        stu.setName("张三");
        citation.setStu(stu);

        //克隆奖状对象
        Citation citation1 =citation.clone();
        citation1.getStu().setName("李四");//=>stu1.setName("李四");
//        citation.setName("张三");
//        citation1.setName("李四");

        //调用show方法
        citation.show();
        citation1.show();

    }
}
