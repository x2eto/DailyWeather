/*
 * Copyright 2017, The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.eyow.daily.data.local;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Dao;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.eyow.daily.data.local.converter.DateConverter;
import com.eyow.daily.data.local.converter.SiteConverter;
import com.eyow.daily.data.local.converter.StringListConverter;
import com.eyow.daily.data.local.dao.ArticleDao;
import com.eyow.daily.data.local.dao.CategoryDao;
import com.eyow.daily.data.local.dao.ChannelDao;
import com.eyow.daily.data.local.dao.FeedDao;
import com.eyow.daily.data.local.dao.OneDao;
import com.eyow.daily.data.local.dao.UserDao;
import com.eyow.daily.data.local.entity.CategoryEntity;
import com.eyow.daily.data.local.entity.ChannelEntity;
import com.eyow.daily.data.local.entity.UserEntity;
import com.eyow.daily.data.remote.model.Article;
import com.eyow.daily.data.remote.model.Feed;
import com.eyow.daily.data.remote.model.OneBean;
import com.eyow.daily.utils.AppExecutors;


import java.util.List;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;

@Database(entities = {
        Feed.class,
        Article.class,
        OneBean.class,
        UserEntity.class,
        ChannelEntity.class,
        CategoryEntity.class
}, version = 1, exportSchema = false)
@TypeConverters({
        DateConverter.class,
        SiteConverter.class,
        StringListConverter.class
})
public abstract class AppDatabase extends RoomDatabase {
    private static final String DATABASE_NAME = "basic-daily-db";

    private static AppDatabase sInstance;
    private static AppExecutors executor;


    public abstract CategoryDao categoryDao();

    public abstract ChannelDao channelDao();

    public abstract UserDao userDao();

    public abstract FeedDao feedDao();

    public abstract OneDao oneDao();

    public abstract ArticleDao articleDao();


    public static AppDatabase getInstance(final Context context, final AppExecutors executors) {
        if (sInstance == null) {
            synchronized (AppDatabase.class) {
                if (sInstance == null) {
                    sInstance = buildDatabase(context.getApplicationContext(), executors);
                }
            }
        }
        return sInstance;
    }


    private static AppDatabase buildDatabase(final Context appContext,
                                             final AppExecutors executors) {
        executor = executors;
        return Room.databaseBuilder(appContext, AppDatabase.class, DATABASE_NAME)
                .addCallback(new Callback() {
                    @Override
                    public void onCreate(@NonNull SupportSQLiteDatabase db) {
                        super.onCreate(db);

                    }
                })
                .build();
    }


    public void insertCategories(final List<CategoryEntity> categories) {
        executor.diskIO().execute(() -> {
            sInstance.runInTransaction(() -> {
                sInstance.categoryDao().insertAll(categories);
            });
        });
    }

    public Flowable<List<CategoryEntity>> loadCategories() {
        return sInstance.categoryDao().getAll();
    }

    public void insertChannels(final List<ChannelEntity> channelEntities) {
        executor.diskIO().execute(() -> {
            sInstance.runInTransaction(() -> {
                sInstance.channelDao().insertAll(channelEntities);
            });
        });
    }

    public Flowable<List<ChannelEntity>> loadChannelsById(String category) {
        return sInstance.channelDao().getChannelsById(category);
    }


    public Completable insertFeed(Feed feed) {
        return sInstance.feedDao().insert(feed);
    }

    public Single<Integer> deleteFeeds(List<Feed> feeds) {
        return sInstance.feedDao().deleteAll(feeds);
    }


    public Completable insertArticle(Article article) {
        return sInstance.articleDao().insert(article);
    }

    public Single<Integer> deleteArticles(List<Article> list) {
        return sInstance.articleDao().deleteAll(list);
    }

    public Flowable<List<Article>> loadArticles() {
        return sInstance.articleDao().getAll();
    }

    public Flowable<List<Feed>> loadFeeds() {
        return sInstance.feedDao().getAll();
    }

    public void insertOneData(OneBean one) {
        executor.diskIO().execute(() -> {
            sInstance.runInTransaction(() -> {
                sInstance.oneDao().insert(one);
            });
        });
    }

    public Flowable<OneBean> searchOneData(String date) {
        return sInstance.oneDao().getDataByDate(date);
    }

    private static final Migration MIGRATION_1_2 = new Migration(1, 2) {

        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {


        }
    };
}
