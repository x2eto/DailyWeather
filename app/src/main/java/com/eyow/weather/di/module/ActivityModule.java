package com.eyow.weather.di.module;

import com.eyow.weather.MainActivity;
import com.eyow.weather.ui.gank.GankModule;
import com.eyow.weather.ui.pictures.PicturesActivity;

import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class ActivityModule {
    @ContributesAndroidInjector(modules = GankModule.class)
    abstract MainActivity contributeMainActivity();

    @ContributesAndroidInjector()
    abstract PicturesActivity contributePicturesActivity();

}