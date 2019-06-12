package com.eyow.weather.data.repository;


import com.eyow.weather.utils.network.HttpClientFactory;
import com.eyow.weather.data.remote.api.WeatherApi;
import com.eyow.weather.data.remote.model.HeWeathers;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.eyow.weather.data.ConstantsKt.HEWEATHER_URL;


/**
 * Created by lsl on 2016/11/25.
 */

public class WeathersRepository {
    private WeatherApi weatherService;


    public WeathersRepository() {
        OkHttpClient okHttpClient = HttpClientFactory.getInstance().getClient();

        weatherService = new Retrofit.Builder()
                .client(okHttpClient)
                .baseUrl(HEWEATHER_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .build().create(WeatherApi.class);
    }


    /**
     * 获取城市天气
     */
    public Observable<HeWeathers> getHeWeather(String city) {
        return weatherService.getHeWeathers(city, HEWEATHER_URL)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }
}
