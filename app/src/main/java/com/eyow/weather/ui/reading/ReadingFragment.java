package com.eyow.weather.ui.reading;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseFragment;
import com.eyow.weather.data.Resource;
import com.eyow.weather.data.local.entity.ChannelEntity;
import com.eyow.weather.data.remote.model.Feed;
import com.eyow.weather.data.repository.ReadingRepository;
import com.eyow.weather.databinding.FragmentReadingBinding;
import com.eyow.weather.ui.pictures.RecyclerViewDelegate;

import dagger.android.support.AndroidSupportInjection;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class ReadingFragment extends BaseFragment implements RecyclerViewDelegate {
    private static final String TAG = "ReadingFragment";

    private static final String ARG_CATEGORY = "arg_category";

    @Inject
    ReadingRepository repository;

    private String category;
    private FeedsAdapter adapter;
    private FragmentReadingBinding binding;


    public static ReadingFragment newInstance(String category) {
        ReadingFragment fragment = new ReadingFragment();
        Bundle bundle = new Bundle();
        bundle.putString(ARG_CATEGORY, category);
        fragment.setArguments(bundle);
        return fragment;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidSupportInjection.inject(this);
        category = getArguments().getString(ARG_CATEGORY);
    }


    private void initData() {
        final Observer observerFeed = new Observer<List<Feed>>() {
            @Override
            public void onSubscribe(Disposable d) {

            }


            @Override
            public void onNext(List<Feed> feeds) {
                Log.d(TAG, "onNext: ");
                adapter.setData(feeds);
            }


            @Override
            public void onError(Throwable e) {
                Log.d(TAG, "onError: " + e.getMessage());
            }


            @Override
            public void onComplete() {
                if (binding.srlReading.isRefreshing()) {
                    binding.srlReading.setRefreshing(false);
                }
            }
        };
//        repository.loadChannel("wow")
//                .flatMap((Function<Resource<List<ChannelEntity>>, ObservableSource<List<Feed>>>)
//                        resource -> {
//                            if (resource.isLoaded()) {
//                                return repository.loadFeed(resource.data.get(0).id, 1);
//                            } else {
//                                return null;
//                            }
//                        })
//                .subscribe(observerFeed);
        repository.loadChannel("wow")
                .flatMap((Function<List<ChannelEntity>, ObservableSource<List<Feed>>>)
                        channels -> repository.loadFeed(channels.get(0).id, 1))
                .subscribe(observerFeed);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_reading, container, false);
        adapter = new FeedsAdapter(new ArrayList<>(), this);
        binding.rvReading.setAdapter(adapter);
        binding.rvReading.setHasFixedSize(true);
        binding.srlReading.setOnRefreshListener(() -> initData());
        return binding.getRoot();
    }


    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initData();
    }


    @Override
    public void onItemClick(Feed feed) {
        Intent intent = FeedWebActivity.newIntent(this.getActivity(), feed.url, feed.title);
        startActivity(intent);
    }


    @Override
    public void onLoadMore() {

    }
}
