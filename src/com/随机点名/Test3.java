package com.随机点名;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Test3 {
    //班级里有5名学生，要求被点到的不会再被点到，但是如果班级中所有的学生都点完了，需要开启第二次点名。
    public static void main(String[] args) {
        //1.定义集合
        ArrayList<String> list1 = new ArrayList<>();
        //2.添加数据
        Collections.addAll(list1,"范闲","范建","范统","杜子腾","宋合泛","侯笼腾","朱益群","朱司令","杜骑燕","袁明媛");
        //3.创建一个已经被点到的学生名字的集合
        ArrayList<String> list2 = new ArrayList<>();

        //外循环：表示轮数
        for (int i = 1; i <= 10; i++) {
            System.out.println("===============第"+ i +"轮点名开始了==================");
            //4.外部一开始就获取集合的长度
            int count = list1.size();

            //5..随机点名
            Random r = new Random();
            for (int j = 0; j < count; j++) {
                int index = r.nextInt(list1.size());
                String name = list1.remove(index);
                list2.add(name);
                System.out.println(name);
            }
            //一轮点名结束
            //list1空了，list2 10个学生的名字
            list1.addAll(list2);
            list2.clear();
        }
    }
}
