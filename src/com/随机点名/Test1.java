package com.随机点名;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;


public class Test1 {
    //班级里面有N个学生，学生属性姓名、年龄，实现随机点名
    public static void main(String[] args) {


        //1.定义集合
        ArrayList<String> list = new ArrayList<>();
        //2.添加数据
        Collections.addAll(list,"范县","范剑","宋合范","朱逸群","圆明园");
        //3.随机点名
//        Random r = new Random();
//        int index =r.nextInt(list.size());
//        String name = list.get(index);
//        System.out.println(name);

        Collections.shuffle(list);
        String name =list.get(0);
        System.out.println(name);
    }

}
