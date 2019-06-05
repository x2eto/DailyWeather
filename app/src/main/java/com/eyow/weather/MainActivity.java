package com.eyow.weather;

import android.content.Intent;
import android.os.Bundle;
import android.support.design.widget.NavigationView;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.widget.Toolbar;
import android.view.MenuItem;

import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.data.repository.GankRepository;
import com.eyow.weather.modules.about.AboutActivity;
import com.eyow.weather.modules.gank.GankFragment;
import com.eyow.weather.modules.gank.GankPresenter;
import com.eyow.weather.modules.pictures.PicturesActivity;
import com.eyow.weather.modules.setting.SettingsActivity;
import com.eyow.weather.modules.weather.WeatherActivity;
import com.eyow.weather.utils.ActivityUtils;


public class MainActivity extends BaseActivity {

    private static final String TAG = "MainActivity";
    private DrawerLayout mDrawerLayout;
    private GankPresenter mGankPresenter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        //DataBindingUtil.setContentView(this,R.layout.activity_main );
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

        GankFragment fragment = (GankFragment) getSupportFragmentManager().findFragmentById(R.id.contentFrame);
        if (fragment == null) {
            // Create the fragment
            fragment = GankFragment.newInstance();
            ActivityUtils.addFragmentToActivity(
                    getSupportFragmentManager(), fragment, R.id.contentFrame);
        }
        mGankPresenter = new GankPresenter(new GankRepository(), fragment);
        fragment.setPresenter(mGankPresenter);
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
        navigationView.setNavigationItemSelectedListener(
                new NavigationView.OnNavigationItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(MenuItem menuItem) {
                        switch (menuItem.getItemId()) {
                            case R.id.nav_gank:
                                // TODO Gank
                                break;
                            case R.id.nav_picture:
                                // TODO 图片
                                startActivity(new Intent(MainActivity.this, PicturesActivity.class));
                                break;
                            case R.id.nav_weather:
                                // TODO 天气
                                startActivity(new Intent(MainActivity.this, WeatherActivity.class));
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
                        // Close the navigation drawer when an item is selected.
                        menuItem.setChecked(true);
                        mDrawerLayout.closeDrawers();
                        return true;
                    }
                });
    }
}
