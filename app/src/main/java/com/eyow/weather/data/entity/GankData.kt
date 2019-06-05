package com.eyow.weather.data.entity

import com.google.gson.annotations.SerializedName

/**
 * Created by lsl on 2017/1/3.
 * 返回数据
 */
class GankData : BaseGank() {


    var results: Result? = null
    var category: List<String>? = null

    inner class Result {

        @SerializedName("Android")
        var androidList: List<Gank>? = null
        @SerializedName("iOS")
        var iOSList: List<Gank>? = null
        @SerializedName("拓展资源")
        var expandList: List<Gank>? = null
        @SerializedName("休息视频")
        var videoList: List<Gank>? = null
        @SerializedName("瞎推荐")
        var recommendList: List<Gank>? = null
        @SerializedName("福利")
        var meizhiList: List<Gank>? = null
    }
}
