package com.eyow.weather.data.remote.model;

import android.os.Parcel;
import android.os.Parcelable;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/24 0024 13:36
 */
public class Site implements Parcelable {
    /**
     * cat_cn : 趣味软件/游戏
     * cat_en : apps
     * desc : 分享免费、小巧、实用、有趣、绿色的软件
     * feed_id : feed/http://feed.appinn.com/
     * icon : http://ww3.sinaimg.cn/large/0066P23Wjw1f7efqelrh4j30300300si.jpg
     * id : appinn
     * name : 小众软件
     * subscribers : 43451
     * type : rss
     * url : http://www.appinn.com
     */

    public String cat_cn;
    public String cat_en;
    public String desc;
    public String feed_id;
    public String icon;
    public String id;
    public String name;
    public int subscribers;
    public String type;
    public String url;

    @Override
    public int describeContents() { return 0; }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cat_cn);
        dest.writeString(this.cat_en);
        dest.writeString(this.desc);
        dest.writeString(this.feed_id);
        dest.writeString(this.icon);
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeInt(this.subscribers);
        dest.writeString(this.type);
        dest.writeString(this.url);
    }

    public Site() {}

    protected Site(Parcel in) {
        this.cat_cn = in.readString();
        this.cat_en = in.readString();
        this.desc = in.readString();
        this.feed_id = in.readString();
        this.icon = in.readString();
        this.id = in.readString();
        this.name = in.readString();
        this.subscribers = in.readInt();
        this.type = in.readString();
        this.url = in.readString();
    }

    public static final Parcelable.Creator<Site> CREATOR = new Parcelable.Creator<Site>() {
        @Override
        public Site createFromParcel(Parcel source) {return new Site(source);}

        @Override
        public Site[] newArray(int size) {return new Site[size];}
    };
}
