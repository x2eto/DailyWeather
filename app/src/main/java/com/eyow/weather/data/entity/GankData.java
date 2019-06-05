package com.eyow.weather.data.entity;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * Created by lsl on 2017/1/3.
 */
public class GankData extends BaseGank{


    public Result results;
    public List<String> category;

    public class Result {

        @SerializedName("Android") public List<Gank> androidList;
        @SerializedName("iOS") public List<Gank> iOSList;
        @SerializedName("拓展资源") public List<Gank> expandList;
        @SerializedName("休息视频") public List<Gank> videoList;
        @SerializedName("瞎推荐") public List<Gank> recommendList;
        @SerializedName("福利") public List<Gank> meizhiList;
    }
}
