package com.eyow.daily.ui.setting;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseActivity;

public class SettingActivity extends BaseActivity {

    public static void start(Context context) {
        Intent intent = new Intent(context, SettingActivity.class);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);
    }

    @Override
    public boolean canBack() {
        return true;
    }
}
