package com.eyow.daily.ui.reading;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.Toast;

import androidx.databinding.DataBindingUtil;


import com.eyow.daily.R;
import com.eyow.daily.base.BaseActivity;
import com.eyow.daily.data.remote.model.Feed;
import com.eyow.daily.data.repository.ReadingRepository;
import com.eyow.daily.databinding.ActivityFeedWebBinding;
import com.eyow.daily.widget.ProgressWebView;

import javax.inject.Inject;

import dagger.android.AndroidInjection;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;

public class FeedWebActivity extends BaseActivity {
    private static final String EXTRA_FEED = "extra_feed";
    private static final String EXTRA_FAVORITE = "extra_favorite";

    private ActivityFeedWebBinding binding;
    private ProgressWebView webView;
    private Feed feed;
    private boolean isFavorite;

    @Inject
    ReadingRepository repository;


    public static Intent newIntent(Context context, Feed feed, boolean isFavorite) {
        Intent intent = new Intent(context, FeedWebActivity.class);
        intent.putExtra(EXTRA_FEED, feed);
        intent.putExtra(EXTRA_FAVORITE, isFavorite);
        return intent;
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidInjection.inject(this);
        feed = getIntent().getParcelableExtra(EXTRA_FEED);
        isFavorite = getIntent().getBooleanExtra(EXTRA_FAVORITE, false);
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
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R.id.web_bar_favorite).setVisible(!isFavorite);

        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.web_bar_favorite:
                onSaveDb();
                return true;
            case R.id.web_bar_refresh:
                webView.refresh();
                return true;
            case R.id.web_bar_share:
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT, feed.url);
                startActivity(Intent.createChooser(intent, "分享"));
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    private void onSaveDb() {
        repository.saveFavorite(feed).subscribe(new Action() {
            @Override
            public void run() throws Exception {
                toast("收藏成功！");
            }
        }, new Consumer<Throwable>() {
            @Override
            public void accept(Throwable throwable) throws Exception {

            }
        });
    }

    private void toast(String txt) {
        Toast.makeText(FeedWebActivity.this, txt, Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean canBack() {
        return true;
    }

    /**
     * 分享前必须执行本代码，主要用于兼容SDK18以上的系统
     */
    private static void checkFileUriExposure() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR2) {
            StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
            StrictMode.setVmPolicy(builder.build());
            builder.detectFileUriExposure();
        }
    }
}
