package com.eyow.weather.ui.article;

import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;


public class ArticleActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gank);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
    }
}
