package com.principle.里式代换原则.after;



public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle r =new Rectangle();
        r.setWidth(10);
        r.setLength(20);
        resize(r);
        printLengthAndWidth(r);
    }

    //扩宽方法
    public static void resize(Rectangle rectangle){
        while(rectangle.getWidth()<=rectangle.getLength()){
            rectangle.setWidth(rectangle.getWidth()+1);
        }
    }

    public static void printLengthAndWidth(Quadrilateral quadrilateral){
        System.out.println(quadrilateral.getLength());
    }
}
