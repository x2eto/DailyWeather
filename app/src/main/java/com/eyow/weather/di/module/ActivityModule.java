package com.eyow.weather.di.module;

import com.eyow.weather.MainActivity;
import com.eyow.weather.ui.article.ArticleActivity;
import com.eyow.weather.ui.article.ArticleModule;
import com.eyow.weather.ui.pictures.PicturesActivity;

import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class ActivityModule {
    @ContributesAndroidInjector(modules = ArticleModule.class)
    abstract MainActivity contributeMainActivity();

    @ContributesAndroidInjector()
    abstract PicturesActivity contributePicturesActivity();

    @ContributesAndroidInjector(modules = ArticleModule.class)
    abstract ArticleActivity contributeArticleActivity();

}