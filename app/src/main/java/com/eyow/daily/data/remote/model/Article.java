package com.eyow.daily.data.remote.model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;

import com.google.gson.annotations.SerializedName;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/4 0004
 */
@Entity(primaryKeys = "id")
public class Article implements Parcelable {

    /**
     * _id : 5d19f32b9d2122774f0cd8d2
     * createdAt : 2019-07-01T11:48:59.726Z
     * desc : 2019 最前沿的几个 Flutter 实践：微信、咸鱼、美团
     * publishedAt : 2019-07-01T11:49:08.311Z
     * source : web
     * type : Android
     * url : https://mp.weixin.qq.com/s/TyjwBASNvxnQNXtC3zCG1w
     * used : true
     * who : 潇湘剑雨
     */

    @SerializedName("_id")
    @NonNull
    public String id;
    @SerializedName("createdAt")
    public String createdAt;
    @SerializedName("desc")
    public String title;
    @SerializedName("publishedAt")
    public String publishedAt;
    @SerializedName("source")
    public String source;
    @SerializedName("type")
    public String type;
    @SerializedName("url")
    public String url;
    @SerializedName("used")
    public boolean used;
    @SerializedName("who")
    public String who;
    public String icon;
    @Ignore
    public boolean selected;

    public Article() {}

    public Article(@NonNull Feed feed) {
        if (feed != null) {
            this.id = feed.id;
            this.title = feed.title;
            this.publishedAt = feed.publishedAt;
            this.url = feed.url;
            this.icon = feed.site.icon;
            this.who = feed.site.name;
        }
    }

    public boolean isSelected() {
        return selected;
    }


    public Article setSelected(boolean selected) {
        this.selected = selected;
        return this;
    }

    @Override
    public int describeContents() { return 0; }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.id);
        dest.writeString(this.createdAt);
        dest.writeString(this.title);
        dest.writeString(this.publishedAt);
        dest.writeString(this.source);
        dest.writeString(this.type);
        dest.writeString(this.url);
        dest.writeByte(this.used ? (byte) 1 : (byte) 0);
        dest.writeString(this.who);
        dest.writeString(this.icon);
    }

    protected Article(Parcel in) {
        this.id = in.readString();
        this.createdAt = in.readString();
        this.title = in.readString();
        this.publishedAt = in.readString();
        this.source = in.readString();
        this.type = in.readString();
        this.url = in.readString();
        this.used = in.readByte() != 0;
        this.who = in.readString();
        this.icon = in.readString();
    }

    public static final Parcelable.Creator<Article> CREATOR = new Parcelable.Creator<Article>() {
        @Override
        public Article createFromParcel(Parcel source) {return new Article(source);}

        @Override
        public Article[] newArray(int size) {return new Article[size];}
    };
}
