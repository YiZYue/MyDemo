package com.随机点名;

import java.util.*;

public class Test4 {
    //集合嵌套
    public static void main(String[] args) {
        //1.创建集合
        HashMap<String, ArrayList<String>> hm =new HashMap<>();

        //2.创建单利集合存储城市
        ArrayList<String> city1 = new ArrayList<>();
        Collections.addAll(city1,"南京市","扬州市","苏州市");
        ArrayList<String> city2 = new ArrayList<>();
        Collections.addAll(city2,"武汉市","恩施市","宜昌市");
        ArrayList<String> city3 = new ArrayList<>();
        Collections.addAll(city3,"广州市","东莞市","深圳市");

        hm.put("江苏省",city1);
        hm.put("湖北省",city2);
        hm.put("广东省",city3);

        Set<Map.Entry<String,ArrayList<String>>> entries =hm.entrySet();
        for (Map.Entry<String, ArrayList<String>> entry : entries) {
            String key =entry.getKey();
            ArrayList<String> value =entry.getValue();
            StringJoiner sj = new StringJoiner("，"," "," ");
            for(String city : value){
                sj.add(city);
            }
            System.out.println(key+" = "+sj);
        }

    }
}
