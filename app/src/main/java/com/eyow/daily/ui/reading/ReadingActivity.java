package com.eyow.daily.ui.reading;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;


import com.eyow.daily.R;
import com.eyow.daily.base.BaseActivity;
import com.eyow.daily.data.local.entity.CategoryEntity;
import com.eyow.daily.data.repository.ReadingRepository;
import com.eyow.daily.ui.about.AboutActivity;
import com.eyow.daily.ui.favorite.FavoriteActivity;
import com.eyow.daily.ui.favorite.article.FavoriteArticleActivity;
import com.eyow.daily.ui.reading.article.ArticleFragment;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

import javax.inject.Inject;

import dagger.android.AndroidInjection;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.HasSupportFragmentInjector;

public class ReadingActivity extends BaseActivity implements HasSupportFragmentInjector {
    private static final String TAG = "ReadingActivity";

    ViewPager viewPager;
    TabLayout tabLayout;
    ReadingPagerAdapter pagerAdapter;
    List<CategoryEntity> categories;

    @Inject
    ReadingRepository repository;
    @Inject
    DispatchingAndroidInjector<Fragment> dispatchingAndroidInjector;


    public static void start(Context context) {
        Intent intent = new Intent(context, ReadingActivity.class);
        context.startActivity(intent);
    }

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
        repository.loadCategory(false).subscribe(resource -> {
            if (resource.isLoaded()) {
                initViewPager(resource.data);
                initTabLayout();
            }
        });
    }


    private void initViewPager(List<CategoryEntity> categories) {
        this.categories = categories;
        pagerAdapter = new ReadingPagerAdapter(getSupportFragmentManager());
        viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(pagerAdapter);
        viewPager.setOffscreenPageLimit(categories.size());
    }


    private void initTabLayout() {
        tabLayout = findViewById(R.id.tabs);
        tabLayout.setupWithViewPager(viewPager);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition(), false);
            }


            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }


            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }


    private class ReadingPagerAdapter extends FragmentPagerAdapter {

        ReadingPagerAdapter(FragmentManager fm) { super(fm); }


        @Override
        public Fragment getItem(int position) {
//            return ReadingFragment.newInstance(categories.get(position).enName);
            return ArticleFragment.newInstance(categories.get(position).enName);
        }


        @Nullable
        @Override
        public CharSequence getPageTitle(int position) {
            return categories.get(position).name;
        }


        @Override
        public int getCount() {
            return categories.size();
        }
    }


    @Override
    public AndroidInjector<Fragment> supportFragmentInjector() {
        return dispatchingAndroidInjector;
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
//                FavoriteActivity.start(this);
                FavoriteArticleActivity.start(this);
                return true;
            case R.id.app_bar_about:
                AboutActivity.start(this);
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
