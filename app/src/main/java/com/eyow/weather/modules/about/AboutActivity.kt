package com.eyow.weather.modules.about

import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import androidx.databinding.DataBindingUtil
import android.os.Bundle

import com.eyow.weather.R
import com.eyow.weather.base.BaseActivity
import com.eyow.weather.databinding.ActivityAboutBinding


/**
 * 关于页面
 */
class AboutActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = DataBindingUtil.setContentView<ActivityAboutBinding>(this, R.layout.activity_about)
        bindToolbar(binding.toolbarAbout)

        binding.appName.text = appName()
        binding.versionCode.text = appVersion()
    }


    /**
     * 获取应用名称
     */
    fun appName(): String {
        var packageManager: PackageManager? = null
        var applicationInfo: ApplicationInfo? = null
        try {
            packageManager = applicationContext.packageManager
            applicationInfo = packageManager!!.getApplicationInfo(packageName, 0)
        } catch (e: PackageManager.NameNotFoundException) {
            applicationInfo = null
        }

        return packageManager!!.getApplicationLabel(applicationInfo) as String
    }


    /**
     * 获取app版本号
     */
    fun appVersion(): String {
        try {
            val manager = this.packageManager
            val info = manager.getPackageInfo(this.packageName, 0)
            val version = info.versionName
            return this.getString(R.string.version, version)
        } catch (e: Exception) {
            e.printStackTrace()
            return "?.?.?"
        }

    }


    override fun canBack(): Boolean {
        return true
    }
}
