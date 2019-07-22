package com.eyow.daily.data.repository;

import com.eyow.daily.data.local.AppDatabase;
import com.eyow.daily.data.remote.api.OneApi;
import com.eyow.daily.data.remote.model.OneResponse;
import com.eyow.daily.utils.ResponseTypeAdapterFactory;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import javax.inject.Inject;
import javax.inject.Singleton;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by sl on 2019/6/16.
 */
@Singleton
public class OneRepository {

    private OneApi oneService;
    private AppDatabase db;

    public static final Gson GSON = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd'T'HH:mm:ssZ")
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .registerTypeAdapterFactory(new ResponseTypeAdapterFactory())
            .create();


    @Inject
    public OneRepository(AppDatabase db, OkHttpClient okHttpClient) {
        this.db = db;
        oneService = new Retrofit.Builder()
                .client(okHttpClient)
                .baseUrl("https://api.hibai.cn/")
                .addConverterFactory(GsonConverterFactory.create())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .build().create(OneApi.class);
    }


    public Observable<OneResponse> loadHomeData() {
        return oneService.getHomeData("030111","123456789")
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }
}
