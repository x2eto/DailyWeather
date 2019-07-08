package com.eyow.daily.ui.reading;


import com.eyow.daily.ui.reading.article.ArticleFragment;

import dagger.Module;
import dagger.android.ContributesAndroidInjector;

@Module
public abstract class ReadingModule {

    @ContributesAndroidInjector
    abstract ReadingFragment contributeReadingFragment();

    @ContributesAndroidInjector
    abstract ArticleFragment contributeArticleFragment();

}
