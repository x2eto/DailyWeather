package com.eyow.weather.di.component;

import android.app.Application;

import com.eyow.weather.BaseApp;
import com.eyow.weather.di.module.ActivityModule;
import com.eyow.weather.di.module.ApiModule;
import com.eyow.weather.di.module.DbModule;
import com.eyow.weather.di.module.FragmentModule;

import javax.inject.Singleton;

import dagger.BindsInstance;
import dagger.Component;
import dagger.android.support.AndroidSupportInjectionModule;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/13 0013 15:55
 */

@Singleton
@Component(modules = {ApiModule.class, DbModule.class,
        AndroidSupportInjectionModule.class,
        ActivityModule.class, FragmentModule.class})
public interface AppComponent {
    @Component.Builder
    interface Builder {
        @BindsInstance
        Builder application(Application application);

        @BindsInstance
        Builder apiModule(ApiModule apiModule);

        @BindsInstance
        Builder dbModule(DbModule dbModule);

        AppComponent build();
    }

    void inject(BaseApp app);
}
