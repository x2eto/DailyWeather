package com.eyow.weather;

import android.app.Activity;
import android.app.Application;

import com.eyow.weather.data.local.AppDatabase;
import com.eyow.weather.di.component.DaggerAppComponent;
import com.eyow.weather.di.module.ApiModule;
import com.eyow.weather.di.module.DbModule;
import com.eyow.weather.utils.AppExecutors;

import javax.inject.Inject;

import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasActivityInjector;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/13 0013 16:07
 */
public class BaseApp extends Application implements HasActivityInjector {

//    private AppExecutors mAppExecutors;

    @Inject
    DispatchingAndroidInjector<Activity> dispatchingAndroidInjector;

    @Override
    public DispatchingAndroidInjector<Activity> activityInjector() {
        return dispatchingAndroidInjector;
    }

    @Override
    public void onCreate() {
        super.onCreate();
//        mAppExecutors = new AppExecutors();
        DaggerAppComponent.builder()
                .application(this)
                .apiModule(new ApiModule())
                .dbModule(new DbModule())
                .build()
                .inject(this);
    }

//    public AppDatabase getDatabase() {
//        return AppDatabase.getInstance(this, mAppExecutors);
//    }

}
