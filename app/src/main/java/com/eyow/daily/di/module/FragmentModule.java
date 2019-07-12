package com.eyow.daily.di.module;


import com.eyow.daily.ui.picture.PictureFragment;
import com.eyow.daily.ui.reading.ReadingFragment;

import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class FragmentModule {

    @ContributesAndroidInjector
    abstract ReadingFragment contributeReadingFragment();

    @ContributesAndroidInjector
    abstract PictureFragment contributePictureFragment();

}
