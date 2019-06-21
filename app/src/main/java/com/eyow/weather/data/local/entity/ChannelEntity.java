package com.eyow.weather.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;

import com.google.gson.annotations.SerializedName;

/**
 * Created by sl on 2019/6/16.
 */
@Entity(primaryKeys = "uid")
public class ChannelEntity {

    /**
     * _id : 57c83792421aa97cada9b79d
     * created_at : 2016-09-01T22:13:38.420Z
     * icon : http://ww2.sinaimg.cn/large/610dc034gw1f9sg2pq9ufj202s02s0sj.jpg
     * id : qdaily
     * title : 好奇心日报
     */

    @SerializedName("_id")
    @NonNull
    public String uid;
    @SerializedName("created_at")
    public String createdAt;
    public String icon;
    public String id;
    public String title;
}
