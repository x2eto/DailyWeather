package com.eyow.weather.base

import android.app.Application
import com.eyow.weather.data.local.AppDatabase
import com.eyow.weather.utils.AppExecutors


/**
 * Created by adve on 2016/7/4.
 */
class BaseApp : Application() {

    private var mAppExecutors: AppExecutors? = null

    override fun onCreate() {
        super.onCreate()

        mAppExecutors = AppExecutors()
    }

    fun getDatabase(): AppDatabase {
        return AppDatabase.getInstance(this, mAppExecutors)
    }

}
