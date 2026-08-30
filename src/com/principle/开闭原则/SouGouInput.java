//搜狗输入法有很多款样式，每次增加新的样式直接在外部定义好他的属性，不要修改皮肤切换的底层代码

package com.principle.开闭原则;

public class SouGouInput {
    private AbstractSkin skin;

    public void setSkin(AbstractSkin skin){
        this.skin = skin;
    }

    public void display(){
        skin.display();
    }
}
