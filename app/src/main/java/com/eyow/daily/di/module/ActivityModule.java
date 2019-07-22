package com.eyow.daily.di.module;

import com.eyow.daily.MainActivity;
import com.eyow.daily.ui.favorite.FavoriteActivity;
import com.eyow.daily.ui.favorite.article.FavoriteArticleActivity;
import com.eyow.daily.ui.home.HomeModule;
import com.eyow.daily.ui.picture.PictureActivity;
import com.eyow.daily.ui.picture.PictureModule;
import com.eyow.daily.ui.reading.FeedWebActivity;
import com.eyow.daily.ui.reading.ReadingActivity;
import com.eyow.daily.ui.reading.ReadingModule;
import com.eyow.daily.ui.reading.article.ArticleWebActivity;
import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class ActivityModule {

    @ContributesAndroidInjector(modules = ReadingModule.class)
    abstract ReadingActivity contributeReadingActivity();

    @ContributesAndroidInjector()
    abstract FeedWebActivity contributeFeedWebActivity();

    @ContributesAndroidInjector()
    abstract FavoriteActivity contributeFavoriteActivity();

    @ContributesAndroidInjector()
    abstract ArticleWebActivity contributeArticleWebActivity();

    @ContributesAndroidInjector()
    abstract FavoriteArticleActivity contributeFavoriteArticleActivity();

    @ContributesAndroidInjector(modules = PictureModule.class)
    abstract PictureActivity contributePictureActivity();

    @ContributesAndroidInjector(modules = HomeModule.class)
    abstract MainActivity contributeMainActivity();
}