package com.eyow.weather.ui.setting;

import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;

public class SettingsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings_activity);
        Toolbar toolbar = findViewById(R.id.toolbar_setting);
        bindToolbar(toolbar);
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.settings, SettingsFragment.newInstance())
                .commit();

    }

    @Override
    public boolean canBack() {
        return true;
    }

}