package com.eyow.weather.data.api

import com.eyow.weather.data.entity.HeWeathers

import io.reactivex.Observable
import retrofit2.http.GET
import retrofit2.http.Query


/**
 * Created by adve on 2016/7/4.
 */
interface WeatherApi {

    @GET("/v5/weather")
    fun getHeWeathers(
            @Query("city") city: String, @Query("key") key: String, @Query("lang") lang: String): Observable<HeWeathers>
}
