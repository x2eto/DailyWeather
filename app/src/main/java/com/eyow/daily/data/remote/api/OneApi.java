package com.eyow.daily.data.remote.api;

import com.google.gson.JsonObject;

import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/12 0012
 */
public interface OneApi {
    @FormUrlEncoded
    @POST("/api/index/index")
    Observable<JsonObject> getHomeData(@Field("TransCode") String transCode,
                                       @Field("OpenId") String openId);
}
