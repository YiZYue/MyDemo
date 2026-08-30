//正方形继承长方形，重写了父类方法，违背里氏代换原则

package com.principle.里式代换原则.brefore;

public class RectangleDemo {
    public static void main(String[] args){
       Rectangle r =new Rectangle();
       r.setWidth(10);
       r.setLength(20);
       resize(r);
       printLengthAndWidth(r);

       System.out.println("==================");
       Square s =new Square();
       s.setLength(10);
       resize(s);
       printLengthAndWidth(s);
    }

    //扩宽方法
    public static void resize(Rectangle rectangle){
        //如果宽比长小，进行扩宽方法
        while(rectangle.getWidth()<=rectangle.getLength()){
            rectangle.setWidth(rectangle.getWidth()+1);
        }
    }

    //打印输出
    public static void printLengthAndWidth(Rectangle rectangle){
        System.out.println(rectangle.getLength());
        System.out.println(rectangle.getWidth());
    }
}
