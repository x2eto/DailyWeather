package com.eyow.daily.ui.reading;


import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class ReadingModule {

//    @Provides
//    static ReadingRepository provideReadingRepository(AppDatabase db, OkHttpClient httpClient) {
//        return new ReadingRepository(db, httpClient);
//    }

    @ContributesAndroidInjector
    abstract ReadingFragment contributeReadingFragment();

}
