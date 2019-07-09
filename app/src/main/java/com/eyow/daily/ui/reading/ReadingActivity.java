package com.eyow.daily.ui.reading;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseActivity;
import com.eyow.daily.data.local.entity.CategoryEntity;
import com.eyow.daily.data.repository.ReadingRepository;
import com.eyow.daily.ui.about.AboutActivity;
import com.eyow.daily.ui.favorite.FavoriteActivity;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

import javax.inject.Inject;

import dagger.android.AndroidInjection;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.HasSupportFragmentInjector;
import io.reactivex.functions.Consumer;

public class ReadingActivity extends BaseActivity implements HasSupportFragmentInjector, TabDelegate.Listener {
    private static final String TAG = "ReadingActivity";
    ViewPager viewPager;
    TabLayout tabLayout;
    ReadingPagerAdapter pagerAdapter;
    List<CategoryEntity> categories;

    @Inject
    ReadingRepository repository;
    @Inject
    DispatchingAndroidInjector<Fragment> dispatchingAndroidInjector;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidInjection.inject(this);
        DataBindingUtil.setContentView(this, R.layout.activity_reading);
        Toolbar toolbar = findViewById(R.id.toolbar_reading);
        toolbar.setTitle("");
        bindToolbar(toolbar);
        initData();
    }


    private void initData() {
        repository.loadCategory().subscribe(resource -> {
            if (resource.isLoaded()) {
                initViewPager(resource.data);
                initTabLayout();
            }
        }, e -> Log.e(TAG, "accept: " + e.getMessage()));
    }


    private void initViewPager(List<CategoryEntity> categories) {
        this.categories = categories;
        pagerAdapter = new ReadingPagerAdapter(getSupportFragmentManager(), categories);
        viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(pagerAdapter);
        viewPager.setOffscreenPageLimit(categories.size());
    }


    private void initTabLayout() {
        tabLayout = findViewById(R.id.tabs);
        tabLayout.setupWithViewPager(viewPager);
        tabLayout.addOnTabSelectedListener(new TabDelegate(this));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu_main, menu);
        return true;
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.app_bar_collection:
                FavoriteActivity.start(this);
                return true;
            case R.id.app_bar_about:
                AboutActivity.start(this);
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    @Override
    public AndroidInjector<Fragment> supportFragmentInjector() {
        return dispatchingAndroidInjector;
    }

    @Override
    public void onTabSelected(TabLayout.Tab tab) {
        viewPager.setCurrentItem(tab.getPosition(), false);
    }
}
