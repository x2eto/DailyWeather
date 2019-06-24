package com.eyow.weather.ui.favorite;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.data.remote.model.Feed;
import com.eyow.weather.data.repository.ReadingRepository;
import com.eyow.weather.databinding.ActivityFavoriteBinding;
import com.eyow.weather.ui.reading.ActionEvent;
import com.eyow.weather.ui.reading.EndlessOnScrollListener;
import com.eyow.weather.ui.reading.FeedWebActivity;
import com.eyow.weather.ui.reading.FeedsAdapter;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.android.AndroidInjection;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

public class FavoriteActivity extends BaseActivity implements ActionEvent {
    private static final String TAG = "FavoriteActivity";

    @Inject
    ReadingRepository repository;
    private FeedsAdapter adapter;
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
        adapter = new FeedsAdapter(new ArrayList<>(), this);
        EndlessOnScrollListener listener = new EndlessOnScrollListener(this);
        binding.rvFavorite.setAdapter(adapter);
        binding.rvFavorite.setHasFixedSize(true);
        binding.rvFavorite.addOnScrollListener(listener);
        binding.srlFavorite.setOnRefreshListener(() -> {

        });
    }

    private void initData() {
        repository.loadAllFavorite()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(new Consumer<List<Feed>>() {
                    @Override
                    public void accept(List<Feed> feeds) throws Exception {
                        Log.d(TAG, "accept: ");
                        adapter.setData(feeds);
                    }
                }, new Consumer<Throwable>() {
                    @Override
                    public void accept(Throwable throwable) throws Exception {
                        Log.d(TAG, "accept: " + throwable.getMessage());
                    }
                });
    }

    @Override
    public boolean canBack() {
        return true;
    }

    @Override
    public void onItemClick(Feed feed) {
        Intent intent = FeedWebActivity.newIntent(this, feed);
        startActivity(intent);
    }

    @Override
    public void onLoadMore() {

    }
}
