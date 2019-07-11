package com.eyow.weather.ui.article;

import android.os.Bundle;
import android.provider.SyncStateContract;

import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.eyow.weather.ConstantsKt;
import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

import javax.inject.Inject;

import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.HasSupportFragmentInjector;


public class ArticleActivity extends BaseActivity implements HasSupportFragmentInjector {


    ViewPager viewPager;
    TabLayout tabLayout;
    ArticlePagerAdapter pagerAdapter;

    @Inject
    DispatchingAndroidInjector<Fragment> dispatchingAndroidInjector;
    @Inject
    ArticlePresenter articlePresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gank);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        bindToolbar(toolbar);
        initViewPager(articlePresenter.getCategories());
        initTabLayout();
    }

    private void initViewPager(String[] categories) {
        pagerAdapter = new ArticlePagerAdapter(getSupportFragmentManager(), articlePresenter);
        viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(pagerAdapter);
        viewPager.setOffscreenPageLimit(categories.length);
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

    @Override
    public AndroidInjector<Fragment> supportFragmentInjector() {
        return dispatchingAndroidInjector;
    }

}
