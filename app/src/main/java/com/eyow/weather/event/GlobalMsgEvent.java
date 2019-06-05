package com.eyow.weather.event;

import org.greenrobot.eventbus.EventBus;

/**
 * 全局消息事件
 */
public class GlobalMsgEvent {
    public static void postImplementMsg() {
        EventBus.getDefault().post(new GlobalMsgEvent().setMsg("此功能还未实现"));
    }


    private String msg;


    public String getMsg() {
        return msg;
    }


    public GlobalMsgEvent setMsg(String msg) {
        this.msg = msg;
        return this;
    }


    public void post() {
        EventBus.getDefault().post(this);
    }
}
