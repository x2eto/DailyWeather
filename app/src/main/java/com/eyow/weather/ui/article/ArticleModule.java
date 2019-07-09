package com.eyow.weather.ui.article;


import androidx.annotation.Nullable;

import com.eyow.weather.data.local.AppDatabase;
import com.eyow.weather.data.repository.ArticleRepository;
import com.eyow.weather.di.module.ActivityScoped;
import com.eyow.weather.di.module.FragmentScoped;

import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class ArticleModule {

    @Provides
    @ActivityScoped
    @Nullable
    static ArticleRepository provideArticleRepository(AppDatabase db) {
        return new ArticleRepository(db);
    }

    @FragmentScoped
    @ContributesAndroidInjector
    abstract ArticleFragment contributeArticleFragment();

    @ActivityScoped
    @Binds
    abstract ArticleContract.Presenter articlePresenter(ArticlePresenter presenter);
}
