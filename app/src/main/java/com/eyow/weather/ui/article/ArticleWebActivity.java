/*
 * Copyright (C) 2015 Drakeet <drakeet.me@gmail.com>
 *
 * This file is part of Meizhi
 *
 * Meizhi is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Meizhi is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with Meizhi.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.eyow.weather.ui.article;

import android.content.Context;
import android.content.Intent;
import androidx.databinding.DataBindingUtil;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.webkit.WebSettings;
import android.webkit.WebView;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.databinding.ActivityWebBinding;
import com.eyow.weather.widget.ProgressWebView;


/**
 * @author Drakeet
 * @see <https://github.com/drakeet/Meizhi/blob/master/app/src/main/java/me/drakeet/meizhi/ui/WebActivity.java>
 */
public class ArticleWebActivity extends BaseActivity {
    private static final String EXTRA_URL = "extra_gank";
    private static final String EXTRA_TITLE = "extra_title";

    private ActivityWebBinding binding;
    private String gankUrl;
    private String gankTitle;
    private ProgressWebView webView;


    /**
     * Using newIntent trick, return FeedWebActivity Intent, to avoid `public static`
     * constant
     * variable everywhere
     *
     * @return Intent to start FeedWebActivity
     */
    public static Intent newIntent(Context context, String extraURL, String extraTitle) {
        Intent intent = new Intent(context, ArticleWebActivity.class);
        intent.putExtra(EXTRA_URL, extraURL);
        intent.putExtra(EXTRA_TITLE, extraTitle);
        return intent;
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        gankUrl = getIntent().getStringExtra(EXTRA_URL);
        gankTitle = getIntent().getStringExtra(EXTRA_TITLE);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_web);
        bindToolbar(binding.toolbar);
        webView = binding.webView;

        initWebSetting(webView);

        webView.loadUrl(gankUrl);
        if (gankTitle != null) {
            setTitle(gankTitle);
        }
    }


    private void initWebSetting(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setAppCacheEnabled(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setSupportZoom(true);
    }


    @Override
    public void setTitle(CharSequence title) {
        super.setTitle(title);
        binding.title.setSingleLine(true);
        binding.title.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        binding.title.setSelected(true);// 跑马灯效果必加
        binding.title.setText(title);
    }


    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (event.getAction() == KeyEvent.ACTION_DOWN) {
            switch (keyCode) {
                case KeyEvent.KEYCODE_BACK:
                    if (binding.webView.canGoBack()) {
                        binding.webView.goBack();
                    } else {
                        finish();
                    }
                    return true;
            }
        }
        return super.onKeyDown(keyCode, event);
    }


    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
        }
        super.onDestroy();
    }


    @Override
    protected void onPause() {
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
    }


    @Override
    protected void onResume() {
        if (webView != null) {
            webView.onResume();
        }
        super.onResume();
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.menu_web,menu);
        return true;
    }

    @Override
    public boolean canBack() {
        return true;
    }
}
