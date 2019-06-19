package com.eyow.weather.ui.about;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/11 0011 15:08
 */

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

import androidx.databinding.DataBindingUtil;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.databinding.ActivityAboutBinding;
import com.eyow.weather.ui.reading.FeedWebActivity;

/**
 * 关于页面
 */
public class AboutActivity extends BaseActivity {

    public static void start(Context context) {
        Intent intent = new Intent(context, FeedWebActivity.class);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAboutBinding binding = DataBindingUtil.setContentView(this, R.layout.activity_about);
        bindToolbar(binding.toolbarAbout);

        binding.appName.setText(getAppName());
        binding.versionCode.setText(getVersion());
    }


    /**
     * 获取应用名称
     */
    public String getAppName() {
        PackageManager packageManager = null;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = getApplicationContext().getPackageManager();
            applicationInfo = packageManager.getApplicationInfo(getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            applicationInfo = null;
        }
        return (String) packageManager.getApplicationLabel(applicationInfo);
    }


    /**
     * 获取app版本号
     */
    public String getVersion() {
        try {
            PackageManager manager = this.getPackageManager();
            PackageInfo info = manager.getPackageInfo(this.getPackageName(), 0);
            String version = info.versionName;
            return this.getString(R.string.version, version);
        } catch (Exception e) {
            e.printStackTrace();
            return "?.?.?";
        }
    }


    @Override
    public boolean canBack() {
        return true;
    }
}
