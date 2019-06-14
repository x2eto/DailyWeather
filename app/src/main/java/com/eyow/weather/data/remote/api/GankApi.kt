package com.eyow.weather.data.remote.api


import com.eyow.weather.GANK_SIZE
import com.eyow.weather.data.remote.model.AndroidData
import com.eyow.weather.data.remote.model.GankData

import io.reactivex.Observable
import retrofit2.http.GET
import retrofit2.http.Path


/**
 * Created by lsl on 2017/1/3.
 */
interface GankApi {

    @GET("/xiandu/categories")
    fun getReadCategories()

    @GET("/xiandu/data/id/{channel}/count/10/page/{page}")
    fun getReading(@Path("id") id: String, @Path("page") page: Int)

    @GET("/day/history")
    fun getDay()// 获取有效发布日期

    @GET("/history/content/day")
    fun getContentByDay() // 具体某天

    @GET("/search/query/listview/category/{category}/count/{count}/page/{page}")
    fun searchData(@Path("category") category: String, @Path("count") count: Int, @Path("page") page: Int)

    @GET("day/{year}/{month}/{day}")
    fun getGankData(
            @Path("year") year: Int,
            @Path("month") month: Int,
            @Path("day") day: Int): Observable<GankData>

    @GET("/today")
    fun getToday()

    @GET("data/Android/" + GANK_SIZE + "/{page}")
    fun getAndroidData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/IOS/" + GANK_SIZE + "/{page}")
    fun getIOSData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/前端/" + GANK_SIZE + "/{page}")
    fun getWebData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/拓展资源/" + GANK_SIZE + "/{page}")
    fun getExpandData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/福利/" + GANK_SIZE + "/{page}")
    fun getWelfareData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/休息视频/" + GANK_SIZE + "/{page}")
    fun getVideoData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/all/" + GANK_SIZE + "/{page}")
    fun getAllData(@Path("page") page: Int): Observable<AndroidData>
}
