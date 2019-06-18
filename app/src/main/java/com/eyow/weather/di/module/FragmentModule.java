package com.eyow.weather.di.module;


import com.eyow.weather.ui.reading.ReadingFragment;

import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class FragmentModule {

    @ContributesAndroidInjector
    abstract ReadingFragment contributeReadingFragment();

}
