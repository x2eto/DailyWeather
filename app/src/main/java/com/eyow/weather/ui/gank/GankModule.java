package com.eyow.weather.ui.gank;


import androidx.annotation.Nullable;

import com.eyow.weather.data.local.AppDatabase;
import com.eyow.weather.data.repository.GankRepository;
import com.eyow.weather.di.module.ActivityScoped;
import com.eyow.weather.di.module.FragmentScoped;

import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class GankModule {

    @Provides
    @ActivityScoped
    @Nullable
    static GankRepository provideGankRepository(AppDatabase db) {
        return new GankRepository(db);
    }

    @FragmentScoped
    @ContributesAndroidInjector
    abstract GankFragment contributeGankFragment();

    @ActivityScoped
    @Binds
    abstract GankContract.Presenter gankPresenter(GankPresenter presenter);
}
