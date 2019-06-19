package com.eyow.weather.ui.reading;

import android.os.Bundle;
import android.util.Log;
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

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.data.remote.model.Category;
import com.eyow.weather.data.repository.ReadingRepository;
import com.eyow.weather.ui.about.AboutActivity;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

import javax.inject.Inject;

import dagger.android.AndroidInjection;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.HasSupportFragmentInjector;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public class ReadingActivity extends BaseActivity implements HasSupportFragmentInjector {
    private static final String TAG = "ReadingActivity   ";

    ViewPager viewPager;
    TabLayout tabLayout;
    ReadingPagerAdapter pagerAdapter;
    List<Category> categories;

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
        repository.loadCategory().subscribe(new Observer<List<Category>>() {
            @Override
            public void onSubscribe(Disposable d) {

            }


            @Override
            public void onNext(List<Category> categories) {
                initViewPager(categories);
                initTabLayout();
            }


            @Override
            public void onError(Throwable e) {
                Log.d(TAG, "onError: ");
            }


            @Override
            public void onComplete() {

            }
        });
//        repository.loadChannel("wow")
//                .flatMap((Function<List<Channel>, ObservableSource<Channel>>)
//                        channels -> Observable.fromIterable(channels))
//                .flatMap((Function<Channel, ObservableSource<List<Feed>>>)
//                        channel -> repository.loadFeed(channel.id, 1))
//                .subscribe(new Observer<List<Feed>>() {
//                    @Override
//                    public void onSubscribe(Disposable d) {
//                        Log.d(TAG, "onSubscribe: ");
//                    }
//
//                    @Override
//                    public void onNext(List<Feed> feeds) {
//                        Log.d(TAG, "onNext: " + feeds.size());
//                    }
//
//                    @Override
//                    public void onError(Throwable e) {
//                        Log.d(TAG, "onError: ");
//                    }
//
//                    @Override
//                    public void onComplete() {
//                        Log.d(TAG, "onComplete: ");
//                    }
//                });

    }


    private void initViewPager(List<Category> categories) {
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
            return ReadingFragment.newInstance(categories.get(position).enName);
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
                return true;
            case R.id.app_bar_about:
                AboutActivity.start(this);
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }

    }
}
