package com.eyow.weather.base;

import android.app.Application;

import com.eyow.funnyday.service.LocationService;
import com.eyow.funnyday.utils.SimpleCacheUtil;

/**
 * Created by adve on 2016/7/4.
 */
public class BaseApp extends Application {

    public LocationService locationService;
    private static SimpleCacheUtil cacheUtil;


    @Override
    public void onCreate() {
        super.onCreate();
        cacheUtil = SimpleCacheUtil.get(this);
        /***
         * 初始化定位sdk，建议在Application中创建
         */
//        locationService = new LocationService(getApplicationContext());
//        SDKInitializer.initialize(getApplicationContext());
    }


    public static SimpleCacheUtil provideSimpleCacheUtil() {
        return cacheUtil;
    }
}
