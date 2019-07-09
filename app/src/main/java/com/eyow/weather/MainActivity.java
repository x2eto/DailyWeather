package com.eyow.weather;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.data.local.AppDatabase;
import com.eyow.weather.ui.about.AboutActivity;
import com.eyow.weather.ui.article.ArticleFragment;
import com.eyow.weather.ui.article.ArticlePresenter;
import com.eyow.weather.ui.pictures.PicturesActivity;
import com.eyow.weather.ui.setting.SettingsActivity;
import com.eyow.weather.utils.ActivityUtils;
import com.google.android.material.navigation.NavigationView;

import dagger.android.AndroidInjection;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.HasSupportFragmentInjector;

import javax.inject.Inject;


public class MainActivity extends BaseActivity implements HasSupportFragmentInjector {

    private static final String TAG = "MainActivity";
    private DrawerLayout mDrawerLayout;

    @Inject
    DispatchingAndroidInjector<Fragment> dispatchingAndroidInjector;
    @Inject
    AppDatabase database;
    @Inject
    ArticleFragment mFragment;
    @Inject
    ArticlePresenter articlePresenter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidInjection.inject(this);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        mDrawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, mDrawerLayout, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        mDrawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setItemIconTintList(null);
        navigationView.setItemTextColor(null);
        if (navigationView != null) {
            setupDrawerContent(navigationView);
        }

        ArticleFragment fragment = (ArticleFragment) getSupportFragmentManager().findFragmentById(R.id.contentFrame);
        if (fragment == null) {
            // Create the fragment
            fragment = mFragment;
            ActivityUtils.addFragmentToActivity(getSupportFragmentManager(),
                    fragment, R.id.contentFrame);
        }
        articlePresenter.takeView(fragment);
        fragment.setPresenter(articlePresenter);
    }


    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    private void setupDrawerContent(NavigationView navigationView) {
        navigationView.setNavigationItemSelectedListener(menuItem -> {
            switch (menuItem.getItemId()) {
                case R.id.nav_gank:
                    // TODO GankEntity
                    break;
                case R.id.nav_picture:
                    //  图片
                    startActivity(new Intent(MainActivity.this, PicturesActivity.class));
                    break;
                case R.id.nav_set:
                    startActivity(new Intent(MainActivity.this, SettingsActivity.class));
                    break;
                case R.id.nav_about:
                    startActivity(new Intent(MainActivity.this, AboutActivity.class));
                    break;
                default:
                    break;
            }
            menuItem.setChecked(true);
            mDrawerLayout.closeDrawers();
            return true;
        });
    }

    @Override
    public AndroidInjector<Fragment> supportFragmentInjector() {
        return dispatchingAndroidInjector;
    }
}
