package com.eyow.daily.data.repository;

import androidx.annotation.NonNull;

import com.eyow.daily.Constants;
import com.eyow.daily.data.NetworkBoundResource;
import com.eyow.daily.data.Resource;
import com.eyow.daily.data.local.AppDatabase;
import com.eyow.daily.data.local.entity.CategoryEntity;
import com.eyow.daily.data.local.entity.ChannelEntity;
import com.eyow.daily.data.remote.api.ReadingApi;
import com.eyow.daily.data.remote.model.Article;
import com.eyow.daily.data.remote.model.Feed;
import com.eyow.daily.utils.ResponseTypeAdapterFactory;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.inject.Inject;
import javax.inject.Singleton;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Path;

import static com.eyow.daily.Constants.XIANDU_BASE_URL;

/**
 * Created by sl on 2019/6/16.
 */
@Singleton
public class ReadingRepository {

    private ReadingApi readingService;
    private AppDatabase db;

    public static final Gson GSON = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd'T'HH:mm:ssZ")
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .registerTypeAdapterFactory(new ResponseTypeAdapterFactory())
            .create();


    @Inject
    public ReadingRepository(AppDatabase db, OkHttpClient okHttpClient) {
        this.db = db;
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
    public Observable<Resource<List<CategoryEntity>>> loadCategory(boolean isFeed) {
        return new NetworkBoundResource<List<CategoryEntity>, List<CategoryEntity>>() {
            @Override
            protected void saveCallResult(@NonNull List<CategoryEntity> item) {
                db.insertCategories(item);
            }


            @Override
            protected boolean shouldFetch() {
                return true;
            }


            @NonNull
            @Override
            protected Flowable<List<CategoryEntity>> loadFromDb() {
                return db.loadCategories();
            }


            @NonNull
            @Override
            protected Observable<Resource<List<CategoryEntity>>> createCall() {
                return isFeed ? readingService.getReadCategories()
                        .flatMap(categories -> Observable.just(categories == null
                                ? Resource.error("", new ArrayList())
                                : Resource.success(categories)))
                        : Observable.just(Resource.success(createCategories()));
            }
        }.getAsObservable();
    }


    /**
     * 获取子分类
     */
    public Observable<List<ChannelEntity>> loadChannel(String category) {
        return readingService.getSubCategory(category)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }


    public Observable<Resource<List<ChannelEntity>>> fetchChannel(String category) {
        return new NetworkBoundResource<List<ChannelEntity>, List<ChannelEntity>>() {
            @Override
            protected void saveCallResult(@NonNull List<ChannelEntity> item) {
                db.insertChannels(item);
            }


            @Override
            protected boolean shouldFetch() {
                return true;
            }


            @NonNull
            @Override
            protected Flowable<List<ChannelEntity>> loadFromDb() {
                return db.loadChannelsById(category);
            }


            @NonNull
            @Override
            protected Observable<Resource<List<ChannelEntity>>> createCall() {
                return readingService.getSubCategory(category)
                        .flatMap(channels -> Observable.just(channels == null
                                ? Resource.error("", new ArrayList())
                                : Resource.success(channels)));
            }
        }.getAsObservable();
    }


    /**
     * 获取阅读数据
     */
    public Observable<List<Feed>> loadFeed(String id, int page) {
        return readingService.getFeed(id, page)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    public Completable saveArticle(Article article) {
        return db.insertArticle(article)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    public Single<Integer> deleteArticles(List<Article> list) {
        return db.deleteArticles(list)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    public Flowable<List<Article>> loadAllArticle() {
        return db.loadArticles()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    public Completable saveFavorite(Feed feed) {
        return db.insertFeed(feed)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    public Single<Integer> deleteFeeds(List<Feed> feeds) {
        return db.deleteFeeds(feeds)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    public Flowable<List<Feed>> loadAllFavorite() {
        return db.loadFeeds()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }


    public Observable<List<Article>> loadArticles(String type, int page) {
        return readingService.getCategoryData(type, page)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread());
    }

    private List<CategoryEntity> createCategories() {
        List<CategoryEntity> list = new ArrayList<>();
        for (int i = 0; i < Constants.categories.length; i++) {
            CategoryEntity category = new CategoryEntity();
            category.id = String.valueOf(i);
            category.name = Constants.categories[i];
            category.enName = Constants.categories[i];
            category.rank = i;
            list.add(category);
        }
        return list;
    }
}
