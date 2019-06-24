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

package com.eyow.weather.data.local;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.eyow.weather.data.local.converter.DateConverter;
import com.eyow.weather.data.local.converter.SiteConverter;
import com.eyow.weather.data.local.converter.StringListConverter;
import com.eyow.weather.data.local.dao.CategoryDao;
import com.eyow.weather.data.local.dao.ChannelDao;
import com.eyow.weather.data.local.dao.FeedDao;
import com.eyow.weather.data.local.dao.GankDao;
import com.eyow.weather.data.local.dao.UserDao;
import com.eyow.weather.data.local.entity.CategoryEntity;
import com.eyow.weather.data.local.entity.ChannelEntity;
import com.eyow.weather.data.local.entity.GankEntity;
import com.eyow.weather.data.local.entity.UserEntity;
import com.eyow.weather.data.remote.model.Feed;
import com.eyow.weather.utils.AppExecutors;

import java.util.List;

import io.reactivex.Flowable;

@Database(entities = {
        Feed.class,
        GankEntity.class,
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

    public abstract GankDao gankDao();

    public abstract CategoryDao categoryDao();

    public abstract ChannelDao channelDao();

    public abstract UserDao userDao();

    public abstract FeedDao feedDao();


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


    public Flowable<List<GankEntity>> loadGanks() {
        return sInstance.gankDao().getAll();
    }


    public void insertGanks(final List<GankEntity> ganks) {
        executor.diskIO().execute(() -> {
            sInstance.runInTransaction(() -> {
                sInstance.gankDao().insertAll(ganks);
            });
        });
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


    public void insertFeed(Feed feed) {
        executor.diskIO().execute(() -> {
            sInstance.runInTransaction(() -> {
                sInstance.feedDao().insert(feed);
            });
        });
    }

    public Flowable<Feed> loadFeed(String id) {
        return sInstance.feedDao().getFeedById(id);
    }

    public Flowable<List<Feed>> loadFeeds() {
        return sInstance.feedDao().getAll();
    }

    public void insertUser(UserEntity user) {
        executor.diskIO().execute(() -> {
            sInstance.runInTransaction(() -> {
                sInstance.userDao().insert(user);
            });
        });
    }

    public void searchUser(int id) {
        sInstance.userDao().getUserById(id);
    }

    private static final Migration MIGRATION_1_2 = new Migration(1, 2) {

        @Override
        public void migrate(@NonNull SupportSQLiteDatabase database) {


        }
    };
}
