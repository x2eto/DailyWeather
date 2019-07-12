package com.eyow.daily.ui.picture;


import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class PictureModule {

    @ContributesAndroidInjector
    abstract PictureFragment contributePictureFragment();
}
