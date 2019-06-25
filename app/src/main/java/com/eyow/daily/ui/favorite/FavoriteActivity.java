package com.eyow.daily.ui.favorite;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseActivity;
import com.eyow.daily.data.repository.ReadingRepository;
import com.eyow.daily.databinding.ActivityFavoriteBinding;

import java.util.ArrayList;

import javax.inject.Inject;

import dagger.android.AndroidInjection;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

public class FavoriteActivity extends BaseActivity implements FavoriteAdapter.OnSlidingClickListener {
    private static final String TAG = "FavoriteActivity";

    @Inject
    ReadingRepository repository;

    private FavoriteAdapter adapter;
    private ActivityFavoriteBinding binding;


    public static void start(Context context) {
        Intent intent = new Intent(context, FavoriteActivity.class);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidInjection.inject(this);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_favorite);
        initToolbar();
        initView();
        initData();
    }

    private void initToolbar() {
        Toolbar toolbar = binding.toolbarFavorite;
        toolbar.setTitle("");
        bindToolbar(toolbar);
    }

    private void initView() {
        adapter = new FavoriteAdapter(new ArrayList<>());
        binding.rvFavorite.setAdapter(adapter);
        binding.rvFavorite.setHasFixedSize(true);
        adapter.setOnSlidListener(this);
        binding.srlFavorite.setOnRefreshListener(() -> {
            if (binding.srlFavorite.isRefreshing()) {
                binding.srlFavorite.setRefreshing(false);
            }
        });
    }

    private void initData() {
        repository.loadAllFavorite()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(feeds -> {
                    Log.d(TAG, "accept: ");
                    adapter.setData(feeds);
                }, throwable -> Log.d(TAG, "accept: " + throwable.getMessage()));
    }

    @Override
    public boolean canBack() {
        return true;
    }

    @Override
    public void onItemClick(View view, int position) {

    }

    @Override
    public void onDeleteCilck(View view, int position) {

    }


}
