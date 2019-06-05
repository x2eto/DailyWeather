package com.eyow.weather.data;

import android.support.annotation.NonNull;

import com.eyow.weather.data.entity.HeWeathers;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;


/**
 * File: WeatherApi
 * Description:
 * Created by eyow on 2017/4/22.
 */
public interface WeatherApi {

    @GET("/v5/weather")
    Observable<HeWeathers> getHeWeathers(
            @NonNull @Query("city") String city, @NonNull @Query("key") String key, @Query("lang") String lang);
}
