package com.eyow.weather.base;

import android.app.Application;

import com.eyow.weather.utils.SimpleCacheUtil;


/**
 * Created by adve on 2016/7/4.
 */
public class BaseApp extends Application {

    private static SimpleCacheUtil cacheUtil;


    @Override
    public void onCreate() {
        super.onCreate();
        cacheUtil = SimpleCacheUtil.get(this);

    }


    public static SimpleCacheUtil provideSimpleCacheUtil() {
        return cacheUtil;
    }
}
