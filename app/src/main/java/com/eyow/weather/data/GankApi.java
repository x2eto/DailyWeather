package com.eyow.weather.data;


import com.eyow.weather.data.entity.AndroidData;
import com.eyow.weather.data.entity.GankData;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Path;


/**
 * Created by lsl on 2017/1/3.
 */
public interface GankApi {

    @GET("day/{year}/{month}/{day}")
    Observable<GankData> getGankData(
            @Path("year") int year,
            @Path("month") int month,
            @Path("day") int day);


    @GET("data/Android/" + Constants.GANK_SIZE + "/{page}")
    Observable<AndroidData> getAndroidData(@Path("page") int page);

    @GET("data/IOS/" + Constants.GANK_SIZE + "/{page}")
    Observable<AndroidData> getIOSData(@Path("page") int page);

    @GET("data/前端/" + Constants.GANK_SIZE + "/{page}")
    Observable<AndroidData> getWebData(@Path("page") int page);

    @GET("data/拓展资源/" + Constants.GANK_SIZE + "/{page}")
    Observable<AndroidData> getExpandData(@Path("page") int page);

    @GET("data/福利/" + Constants.GANK_SIZE + "/{page}")
    Observable<AndroidData> getWelfareData(@Path("page") int page);

    @GET("data/休息视频/" + Constants.GANK_SIZE + "/{page}")
    Observable<AndroidData> getVideoData(@Path("page") int page);

    @GET("data/all/" + Constants.GANK_SIZE + "/{page}")
    Observable<AndroidData> getAllData(@Path("page") int page);
}
