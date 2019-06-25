package com.eyow.daily;

import android.app.Activity;
import android.app.Application;


import com.eyow.daily.di.component.DaggerAppComponent;
import com.eyow.daily.di.module.ApiModule;
import com.eyow.daily.di.module.DbModule;

import javax.inject.Inject;

import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasActivityInjector;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/13 0013 16:07
 */
public class BaseApp extends Application implements HasActivityInjector {


    @Inject
    DispatchingAndroidInjector<Activity> dispatchingAndroidInjector;

    @Override
    public DispatchingAndroidInjector<Activity> activityInjector() {
        return dispatchingAndroidInjector;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        DaggerAppComponent.builder()
                .application(this)
                .apiModule(new ApiModule())
                .dbModule(new DbModule())
                .build()
                .inject(this);
    }

}
