package com.eyow.weather.data.repository;

import com.eyow.weather.data.remote.api.ReadingApi;
import com.eyow.weather.data.remote.model.Category;
import com.eyow.weather.data.remote.model.Channel;
import com.eyow.weather.data.remote.model.Feed;
import com.eyow.weather.utils.network.HttpClientFactory;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.eyow.weather.ConstantsKt.XIANDU_BASE_URL;

/**
 * Created by sl on 2019/6/16.
 */
public class ReadingRepository {

    private ReadingApi readingService;


    public ReadingRepository() {
        OkHttpClient okHttpClient = HttpClientFactory.getInstance().getClient();

        readingService = new Retrofit.Builder()
                .client(okHttpClient)
                .baseUrl(XIANDU_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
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
