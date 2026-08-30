package com.随机点名;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Test2 {
    //班级里面有N个学生，学生属性姓名、年龄，实现随机点名:70%概率随机到男生，30%概率随机到女生
    public static void main(String[] args) {

        //创建集合
        ArrayList<Integer> list =new ArrayList<>();

        //添加数据
        Collections.addAll(list,1,1,1,1,1,1,1);
        Collections.addAll(list,0,0,0);

        //打乱集合中的数据
        Collections.shuffle(list);

        //4.从list的集合中随机抽取0和1
        Random r =new Random();
        int index =r.nextInt(list.size());
        int number = list.get(index);
        System.out.println(number);

        //创建两个集合，分别存储男生和女生的名字
        ArrayList<String> boylist = new ArrayList<>();
        ArrayList<String> girllist = new ArrayList<>();

        Collections.addAll(boylist,"范闲","范建","范统","杜子腾","宋合泛","侯笼腾","朱益群","朱司令");
        Collections.addAll(girllist,"杜骑燕","袁明媛","李猜","田秘密");

        //判断此时是boylist还是girllist里抽取
        if(number ==1){
           int boyIndex = r.nextInt(boylist.size());
           String name = boylist.get(boyIndex);
           System.out.println(name);
        }else{
            int girlIndex = r.nextInt(girllist.size());
            String name = girllist.get(girlIndex);
            System.out.println(name);
        }

    }
}
