package com.eyow.weather.ui.reading;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.webkit.WebSettings;
import android.webkit.WebView;

import androidx.databinding.DataBindingUtil;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.data.remote.model.Feed;
import com.eyow.weather.data.repository.ReadingRepository;
import com.eyow.weather.databinding.ActivityFeedWebBinding;
import com.eyow.weather.widget.ProgressWebView;

import javax.inject.Inject;

import dagger.android.AndroidInjection;

public class FeedWebActivity extends BaseActivity {
    private static final String EXTRA_FEED = "extra_title";

    private ActivityFeedWebBinding binding;
    private ProgressWebView webView;
    private Feed feed;

    @Inject
    ReadingRepository repository;


    public static Intent newIntent(Context context, Feed feed) {
        Intent intent = new Intent(context, FeedWebActivity.class);
        intent.putExtra(EXTRA_FEED, feed);
        return intent;
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidInjection.inject(this);
        feed = getIntent().getParcelableExtra(EXTRA_FEED);

        binding = DataBindingUtil.setContentView(this, R.layout.activity_feed_web);
        bindToolbar(binding.toolbarFeed);
        webView = binding.webView;

        initWebSetting(webView);
        if (feed != null) {
            webView.loadUrl(feed.url);
            if (feed.title != null) {
                setTitle(feed.title);
            }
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
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu_web, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.web_bar_favorite:
                repository.saveFavorite(feed);
                return true;
            case R.id.web_bar_refresh:
                webView.refresh();
                return true;
            case R.id.web_bar_share:
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    @Override
    public boolean canBack() {
        return true;
    }
}
