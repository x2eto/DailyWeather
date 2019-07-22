package com.eyow.daily.ui.home;


import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class HomeModule {

    @ContributesAndroidInjector
    abstract HomeFragment contributeHomeFragment();
}
