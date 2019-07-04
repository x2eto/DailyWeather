package com.eyow.daily.data.remote.model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.TypeConverters;

import com.eyow.daily.data.local.converter.SiteConverter;
import com.google.gson.annotations.SerializedName;

/**
 * Created by sl on 2019/6/16.
 */
@Entity(primaryKeys = "id")
public class Feed implements Parcelable {

    /**
     * _id : 5d05f7049d21227b2c52216f
     * content : 代理
     * cover : null
     * crawled : 1560671178859
     * created_at : 2019-06-16T08:00:04.854Z
     * deleted : false
     * published_at : 2019-06-16T07:36:17.0Z
     * raw : }
     * site : {"cat_cn":"趣味软件/游戏","cat_en":"apps","desc":"分享免费、小巧、实用、有趣、绿色的软件","feed_id":"feed/http://feed.appinn
     * .com/","icon":"http://ww3.sinaimg.cn/large/0066P23Wjw1f7efqelrh4j30300300si.jpg","id":"appinn","name":"小众软件",
     * "subscribers":43451,"type":"rss","url":"http://www.appinn.com"}
     * title : Travlr – 你去过哪些国家？飞过哪？还要去哪里？旅行记录[iPhone/iPad]
     * uid : g5UbvAENJbe6NMi2kOPm/N1NWkE6lp2jm+xoe449DjU=_16b5f40506b:5727dc:5aad3566
     * url : https://www.appinn.com/travlr-for-iphone/
     */
    @SerializedName("_id")
    @NonNull
    public String id;
    public String content;
    @Ignore
    public Object cover;
    public long crawled;
    @SerializedName("created_at")
    public String createdAt;
    public boolean deleted;
    @SerializedName("published_at")
    public String publishedAt;
    public String raw;
    @TypeConverters(SiteConverter.class)
    public Site site;
    public String title;
    public String uid;
    public String url;
    @Ignore
    public boolean selected;


    @NonNull
    public String getId() {
        return id;
    }


    public void setId(@NonNull String id) {
        this.id = id;
    }


    public String getContent() {
        return content;
    }


    public void setContent(String content) {
        this.content = content;
    }


    public long getCrawled() {
        return crawled;
    }


    public void setCrawled(long crawled) {
        this.crawled = crawled;
    }


    public String getCreatedAt() {
        return createdAt;
    }


    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }


    public boolean isDeleted() {
        return deleted;
    }


    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }


    public String getPublishedAt() {
        return publishedAt;
    }


    public void setPublishedAt(String publishedAt) {
        this.publishedAt = publishedAt;
    }


    public String getRaw() {
        return raw;
    }


    public void setRaw(String raw) {
        this.raw = raw;
    }


    public Site getSite() {
        return site;
    }


    public void setSite(Site site) {
        this.site = site;
    }


    public String getTitle() {
        return title;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public String getUid() {
        return uid;
    }


    public void setUid(String uid) {
        this.uid = uid;
    }


    public String getUrl() {
        return url;
    }


    public void setUrl(String url) {
        this.url = url;
    }


    public boolean isSelected() {
        return selected;
    }


    public Feed setSelected(boolean selected) {
        this.selected = selected;
        return this;
    }


    @Override
    public int describeContents() { return 0; }


    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.id);
        dest.writeString(this.content);
        dest.writeLong(this.crawled);
        dest.writeString(this.createdAt);
        dest.writeByte(this.deleted ? (byte) 1 : (byte) 0);
        dest.writeString(this.publishedAt);
        dest.writeString(this.raw);
        dest.writeParcelable(this.site, flags);
        dest.writeString(this.title);
        dest.writeString(this.uid);
        dest.writeString(this.url);
    }


    public Feed() {}


    @Ignore
    protected Feed(Parcel in) {
        this.id = in.readString();
        this.content = in.readString();
        this.crawled = in.readLong();
        this.createdAt = in.readString();
        this.deleted = in.readByte() != 0;
        this.publishedAt = in.readString();
        this.raw = in.readString();
        this.site = in.readParcelable(Site.class.getClassLoader());
        this.title = in.readString();
        this.uid = in.readString();
        this.url = in.readString();
    }


    @Ignore
    public static final Parcelable.Creator<Feed> CREATOR = new Creator<Feed>() {
        @Override
        public Feed createFromParcel(Parcel source) {return new Feed(source);}


        @Override
        public Feed[] newArray(int size) {return new Feed[size];}
    };
}
