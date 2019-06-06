package com.eyow.weather.data.repository;


import com.eyow.weather.utils.network.HttpClientFactory;
import com.eyow.weather.data.api.GankApi;
import com.eyow.weather.data.entity.AndroidData;
import com.eyow.weather.data.entity.GankData;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.eyow.weather.data.ConstantsKt.GANK_BASE_URL;


/**
 * Created by lsl on 2017/1/3.
 */
public class GankRepository {

    private GankApi gankService;


    public GankRepository() {
        OkHttpClient okHttpClient = HttpClientFactory.getInstance().getClient();
        gankService = new Retrofit.Builder()
                .client(okHttpClient)
                .baseUrl(GANK_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .build().create(GankApi.class);
    }


    /**
     * 干货每日数据
     */
    public Observable<GankData> getGankData(int year, int month, int day) {
        return gankService.getGankData(year, month, day)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    /**
     * 干货每日数据
     */
    public Observable<AndroidData> getAndroidData(int page) {
        return gankService.getAndroidData(page)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }
}
