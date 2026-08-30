package com.pattern.创建型模式.原型模式.深克隆;

import java.io.*;

public class CitationTest   {
    public static void main(String[] args) throws Exception {
        //创建原型对象
        Citation citation =new Citation();
        Student stu =new Student();
        stu.setName("张三");
        citation.setStu(stu);

        //创建对象输出流对象
        ObjectOutputStream oos =new ObjectOutputStream(new FileOutputStream("D:/robin/a.txt"));
        //写对象
        oos.writeObject(citation);
        //释放资源
        oos.close();

        //创建输入流对象
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("D:/robin/a.txt"));
        //读取对象
        Citation citation1 =(Citation) ois.readObject();
        //释放资源
        ois.close();
        citation1.getStu().setName("李四");//=>stu1..setName("李四");

        citation.show();
        citation1.show();

    }
}
