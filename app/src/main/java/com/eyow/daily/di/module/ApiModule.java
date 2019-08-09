package com.eyow.daily.di.module;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;


import com.eyow.daily.data.remote.api.OneApi;
import com.eyow.daily.data.remote.api.PictureApi;
import com.eyow.daily.data.remote.api.ReadingApi;
import com.eyow.daily.data.repository.OneRepository;
import com.eyow.daily.utils.AppExecutors;
import com.eyow.daily.utils.SharedPrefUtil;
import com.google.gson.Gson;

import java.io.File;
import java.util.concurrent.TimeUnit;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;


@Module
public class ApiModule {

    public static final String BASE_URL = "http://apis.baidu.com/";
    public static final String PREF_NAME = "APP_PREF_NAME";

    @Provides
    @Singleton
    AppExecutors provideAppExecutors() {
        return new AppExecutors();
    }

    @Provides
    @Singleton
    Gson provideGson() {
        return new Gson();
    }

    @Provides
    @Singleton
    Cache provideCache(Application application) {
        long cacheSize = 10 * 1024 * 1024; // 10 MB
        File httpCacheDirectory = new File(application.getCacheDir(), "http-cache");
        return new Cache(httpCacheDirectory, cacheSize);
    }


    @Provides
    @Singleton
    OkHttpClient provideOkhttpClient(Cache cache) {
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
        httpClient.cache(cache);
        httpClient.addInterceptor(logging);
        httpClient.connectTimeout(60, TimeUnit.SECONDS);
        httpClient.readTimeout(60, TimeUnit.SECONDS);
        return httpClient.build();
    }

    @Provides
    @Singleton
    Retrofit provideRetrofit(Gson gson, OkHttpClient okHttpClient) {
        return new Retrofit.Builder()
                .addConverterFactory(GsonConverterFactory.create(gson))
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .baseUrl(BASE_URL)
                .client(okHttpClient)
                .build();
    }


    @Provides
    @Singleton
    ReadingApi provideReadingApiService(Retrofit retrofit) {
        return retrofit.create(ReadingApi.class);
    }

    @Provides
    @Singleton
    PictureApi providePictureApiService(Retrofit retrofit) {
        return retrofit.create(PictureApi.class);
    }

    @Provides
    @Singleton
    OneApi provideOneApiService(Retrofit retrofit) {
        return retrofit.create(OneApi.class);
    }

    @Singleton
    @Provides
    public SharedPreferences getAppPreferences(Application app) {
        return app.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    @Singleton
    @Provides
    public SharedPrefUtil getPreferencesUtil(Gson gson, SharedPreferences preferences) {
        return new SharedPrefUtil(gson, preferences);
    }


}
