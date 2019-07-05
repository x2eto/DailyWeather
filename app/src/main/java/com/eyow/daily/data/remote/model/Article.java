package com.eyow.daily.data.remote.model;

import androidx.annotation.NonNull;

import com.google.gson.annotations.SerializedName;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/4 0004
 */
public class Article {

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
}
