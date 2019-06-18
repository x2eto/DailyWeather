package com.eyow.weather.data.repository;

import com.eyow.weather.data.local.AppDatabase;
import com.eyow.weather.data.remote.api.ReadingApi;
import com.eyow.weather.data.remote.model.Category;
import com.eyow.weather.data.remote.model.Channel;
import com.eyow.weather.data.remote.model.Feed;
import com.eyow.weather.utils.ResponseTypeAdapterFactory;
import com.eyow.weather.utils.network.HttpClientFactory;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.eyow.weather.ConstantsKt.XIANDU_BASE_URL;

/**
 * Created by sl on 2019/6/16.
 */
@Singleton
public class ReadingRepository {

    private ReadingApi readingService;

    public static final Gson GSON = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd'T'HH:mm:ssZ")
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .registerTypeAdapterFactory(new ResponseTypeAdapterFactory())
            .create();

    @Inject
    public ReadingRepository(AppDatabase db, OkHttpClient okHttpClient) {
        readingService = new Retrofit.Builder()
                .client(okHttpClient)
                .baseUrl(XIANDU_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create(GSON))
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .build().create(ReadingApi.class);
    }


    /**
     * 获取主分类
     */
    public Observable<List<Category>> loadCategory() {
        return readingService.getReadCategories()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }


    /**
     * 获取子分类
     */
    public Observable<List<Channel>> loadChannel(String category) {
        return readingService.getSubCategory(category)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }


    /**
     * 获取阅读数据
     */
    public Observable<List<Feed>> loadFeed(String id, int page) {
        return readingService.getFeed(id, page)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }
}
