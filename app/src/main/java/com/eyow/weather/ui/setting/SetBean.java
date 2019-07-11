package com.eyow.weather.ui.setting;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/11 0011
 */
public class SetBean {

    public int uid;
    public int icon;
    public int right;
    public String title;
    private int type;

    public SetBean uid(int uid) {
        this.uid = uid;
        return this;
    }

    public SetBean icon(int icon) {
        this.icon = icon;
        return this;
    }

    public SetBean right(int right) {
        this.right = right;
        return this;
    }

    public SetBean title(String title) {
        this.title = title;
        return this;
    }

    public SetBean setType(int type) {
        this.type = type;
        return this;
    }
}
