package com.eyow.weather.data.remote.model

import com.eyow.weather.data.local.entity.GankEntity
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
        var androidList: List<GankEntity>? = null
        @SerializedName("iOS")
        var iOSList: List<GankEntity>? = null
        @SerializedName("拓展资源")
        var expandList: List<GankEntity>? = null
        @SerializedName("休息视频")
        var videoList: List<GankEntity>? = null
        @SerializedName("瞎推荐")
        var recommendList: List<GankEntity>? = null
        @SerializedName("福利")
        var meizhiList: List<GankEntity>? = null
    }
}
