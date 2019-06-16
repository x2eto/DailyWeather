package com.eyow.weather.data.repository;

import com.eyow.weather.utils.network.HttpClientFactory;
import com.eyow.weather.data.remote.api.UnsplashApi;
import com.eyow.weather.data.remote.model.UnSplash;

import java.util.List;

import javax.inject.Singleton;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.eyow.weather.ConstantsKt.UNSPLASH_BASE_URL;
import static com.eyow.weather.ConstantsKt.UNSPLASH_CLIENT_ID;

/**
 * File: PicturesRepository
 * Description:
 * Created by eyow on 2019/6/16.
 */

@Singleton
public class PicturesRepository {
    private UnsplashApi unsplashService;


    public PicturesRepository() {
        OkHttpClient okHttpClient = HttpClientFactory.getInstance().getClient();

        unsplashService = new Retrofit.Builder()
                .client(okHttpClient)
                .baseUrl(UNSPLASH_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .build().create(UnsplashApi.class);
    }


    /**
     * 获取某张图片
     */
    public Observable<UnSplash> getPicture(String pictureId) {
        return unsplashService.getPicture(pictureId, UNSPLASH_CLIENT_ID)
                              .subscribeOn(Schedulers.io())
                              .observeOn(AndroidSchedulers.mainThread());
    }


    /**
     * 图片列表
     */
    public Observable<List<UnSplash>> getPictures(int page, int pageSize) {
        return unsplashService.getPictures(UNSPLASH_CLIENT_ID, page, pageSize)
                              .subscribeOn(Schedulers.io())
                              .observeOn(AndroidSchedulers.mainThread());
    }
}
