package com.eyow.weather.data.api


import com.eyow.weather.data.Constants
import com.eyow.weather.data.entity.AndroidData
import com.eyow.weather.data.entity.GankData

import io.reactivex.Observable
import retrofit2.http.GET
import retrofit2.http.Path


/**
 * Created by lsl on 2017/1/3.
 */
interface GankApi {

    @GET("day/{year}/{month}/{day}")
    fun getGankData(
            @Path("year") year: Int,
            @Path("month") month: Int,
            @Path("day") day: Int): Observable<GankData>


    @GET("data/Android/" + Constants.GANK_SIZE + "/{page}")
    fun getAndroidData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/IOS/" + Constants.GANK_SIZE + "/{page}")
    fun getIOSData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/前端/" + Constants.GANK_SIZE + "/{page}")
    fun getWebData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/拓展资源/" + Constants.GANK_SIZE + "/{page}")
    fun getExpandData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/福利/" + Constants.GANK_SIZE + "/{page}")
    fun getWelfareData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/休息视频/" + Constants.GANK_SIZE + "/{page}")
    fun getVideoData(@Path("page") page: Int): Observable<AndroidData>

    @GET("data/all/" + Constants.GANK_SIZE + "/{page}")
    fun getAllData(@Path("page") page: Int): Observable<AndroidData>
}
