package com.eyow.weather.di.module;

import com.eyow.weather.MainActivity;
import com.eyow.weather.ui.favorite.FavoriteActivity;
import com.eyow.weather.ui.gank.GankModule;
import com.eyow.weather.ui.pictures.PicturesActivity;
import com.eyow.weather.ui.reading.FeedWebActivity;
import com.eyow.weather.ui.reading.ReadingActivity;
import com.eyow.weather.ui.reading.ReadingModule;

import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class ActivityModule {
    @ContributesAndroidInjector(modules = GankModule.class)
    abstract MainActivity contributeMainActivity();

    @ContributesAndroidInjector()
    abstract PicturesActivity contributePicturesActivity();

    @ContributesAndroidInjector(modules = ReadingModule.class)
    abstract ReadingActivity contributeReadingActivity();

    @ContributesAndroidInjector()
    abstract FeedWebActivity contributeFeedWebActivity();

    @ContributesAndroidInjector()
    abstract FavoriteActivity contributeFavoriteActivity();

}