package com.eyow.weather.di.module;

import android.app.Application;

import androidx.annotation.NonNull;

import com.eyow.weather.data.local.AppDatabase;
import com.eyow.weather.data.local.dao.GankDao;
import com.eyow.weather.utils.AppExecutors;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;

@Module
public class DbModule {

    @Provides
    @Singleton
    AppDatabase provideDatabase(@NonNull Application application, AppExecutors executors) {
        return AppDatabase.getInstance(application, executors);
    }

    @Provides
    @Singleton
    GankDao provideGankDao(@NonNull AppDatabase appDatabase) {
        return appDatabase.gankDao();
    }

}
