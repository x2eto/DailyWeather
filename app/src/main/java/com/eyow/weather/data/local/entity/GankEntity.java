package com.eyow.weather.data.local.entity;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/11 0011 15:00
 */

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.eyow.weather.data.local.converter.StringListConverter;

import java.util.List;

/**
 * Created by lsl on 2017/1/3.
 */
@Entity(tableName = "gank")
public class GankEntity {
    /**
     * _id : 56cc6d23421aa95caa707c52
     * createdAt : 2015-08-07T01:21:06.112Z
     * desc : 8.7——（1）
     * publishedAt : 2015-08-07T03:57:47.310Z
     * type : 福利
     * url : http://ww2.sinaimg.cn/large/7a8aed7bgw1eutscfcqtcj20dw0i0q4l.jpg
     * used : true
     * who : 张涵宇
     * images : ["http://img.gank.io/ba845fe1-c66b-41a2-a791-bfeaeaa354f7","http://img.gank
     * .io/c2bc3704-07ba-47f8-912c-7db44810afbe"]
     * source : chrome
     */

    @PrimaryKey(autoGenerate = true)
    public int uid;
    public String _id;
    public String createdAt;
    public String desc;
    public String publishedAt;
    public String type;
    public String url;
    public boolean used;
    public String who;
    public String source;
    @TypeConverters(StringListConverter.class)
    public List<String> images;


    public CharSequence publishedTime() {
        return publishedAt.subSequence(0, 10);
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(String publishedAt) {
        this.publishedAt = publishedAt;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }

    public String getWho() {
        return who;
    }

    public void setWho(String who) {
        this.who = who;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }
}
