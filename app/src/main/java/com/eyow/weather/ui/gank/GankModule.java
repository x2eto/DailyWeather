package com.eyow.weather.ui.gank;


import com.eyow.weather.di.module.ActivityScoped;
import com.eyow.weather.di.module.FragmentScoped;

import dagger.Binds;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class GankModule {

    @FragmentScoped
    @ContributesAndroidInjector
    abstract GankFragment contributeGankFragment();

    @ActivityScoped
    @Binds
    abstract GankContract.Presenter taskPresenter(GankPresenter presenter);
}
