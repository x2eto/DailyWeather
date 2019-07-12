package com.eyow.daily.data.remote.api;

import com.google.gson.JsonObject;

import io.reactivex.Observable;
import retrofit2.http.GET;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/12 0012
 */
public interface OneApi {
    //    http://v3.wufazhuce.com:8000
    @GET("/api/onelist/idlist")
    Observable<JsonObject> getHomeData();
}
