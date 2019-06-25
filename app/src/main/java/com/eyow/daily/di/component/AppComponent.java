package com.eyow.daily.di.component;

import android.app.Application;


import com.eyow.daily.BaseApp;
import com.eyow.daily.di.module.ActivityModule;
import com.eyow.daily.di.module.ApiModule;
import com.eyow.daily.di.module.DbModule;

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
        AndroidSupportInjectionModule.class, ActivityModule.class})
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
