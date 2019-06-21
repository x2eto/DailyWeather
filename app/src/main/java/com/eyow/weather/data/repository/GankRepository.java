package com.eyow.weather.data.repository;


import androidx.annotation.NonNull;

import com.eyow.weather.data.NetworkBoundResource;
import com.eyow.weather.data.Resource;
import com.eyow.weather.data.local.AppDatabase;
import com.eyow.weather.data.local.entity.GankEntity;
import com.eyow.weather.data.remote.api.GankApi;
import com.eyow.weather.data.remote.model.AndroidData;
import com.eyow.weather.data.remote.model.GankData;
import com.eyow.weather.utils.network.HttpClientFactory;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.eyow.weather.ConstantsKt.GANK_BASE_URL;


/**
 * Created by lsl on 2017/1/3.
 */
@Singleton
public class GankRepository {

    private GankApi gankService;
    private AppDatabase database;

    @Inject
    public GankRepository(AppDatabase db) {
        database = db;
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

    public Observable<Resource<List<GankEntity>>> getAndroid(int page) {
        return new NetworkBoundResource<List<GankEntity>, AndroidData>() {

            @Override
            protected void saveCallResult(@NonNull AndroidData item) {
                database.insertGanks(item.getResults());
            }

            @Override
            protected boolean shouldFetch() {
                return true;
            }

            @NonNull
            @Override
            protected Flowable<List<GankEntity>> loadFromDb() {
                return database.loadGanks();
            }

            @NonNull
            @Override
            protected Observable<Resource<AndroidData>> createCall() {
                return gankService.getAndroidData(page)
                        .flatMap(androidData -> Observable.just(androidData == null
                                ? Resource.error("", new AndroidData())
                                : Resource.success(androidData)));
            }
        }.getAsObservable();
    }

}
