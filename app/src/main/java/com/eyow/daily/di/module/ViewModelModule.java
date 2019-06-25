package com.eyow.daily.di.module;


import androidx.lifecycle.ViewModelProvider;


import com.eyow.daily.factory.ViewModelFactory;

import dagger.Binds;
import dagger.Module;

@Module
public abstract class ViewModelModule {

    @Binds
    abstract ViewModelProvider.Factory bindViewModelFactory(ViewModelFactory factory);

}