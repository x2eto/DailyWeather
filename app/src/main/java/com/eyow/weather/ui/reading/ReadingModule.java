package com.eyow.weather.ui.reading;


import com.eyow.weather.data.local.AppDatabase;
import com.eyow.weather.data.repository.ReadingRepository;

import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import okhttp3.OkHttpClient;

@Module
public abstract class ReadingModule {

    @Provides
    static ReadingRepository provideReadingRepository(AppDatabase db, OkHttpClient httpClient) {
        return new ReadingRepository(db, httpClient);
    }

    @ContributesAndroidInjector
    abstract ReadingFragment contributeReadingFragment();

}
