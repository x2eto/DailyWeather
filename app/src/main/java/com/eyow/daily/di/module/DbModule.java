package com.eyow.daily.di.module;

import android.app.Application;

import androidx.annotation.NonNull;


import com.eyow.daily.data.local.AppDatabase;
import com.eyow.daily.utils.AppExecutors;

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

}
