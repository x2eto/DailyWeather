package com.eyow.weather.data.remote.model;

import androidx.room.Entity;

import com.google.gson.annotations.SerializedName;

/**
 * Created by sl on 2019/6/16.
 */
@Entity(primaryKeys = "id")
public class Category {

    /**
     * _id : 57c83777421aa97cbd81c74d
     * en_name : wow
     * name : 科技资讯
     * rank : 1
     */
    @SerializedName("_id")
    public String id;
    @SerializedName("en_name")
    public String enName;
    public String name;
    public int rank;
}
