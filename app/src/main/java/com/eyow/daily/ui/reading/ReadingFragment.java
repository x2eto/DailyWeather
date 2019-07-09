package com.eyow.daily.ui.reading;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseFragment;
import com.eyow.daily.data.local.entity.ChannelEntity;
import com.eyow.daily.data.remote.model.Feed;
import com.eyow.daily.data.repository.ReadingRepository;
import com.eyow.daily.databinding.FragmentReadingBinding;
import com.eyow.daily.ui.web.FeedWebActivity;
import com.eyow.daily.widget.RecyclerDelegate;
import com.eyow.daily.widget.EndlessOnScrollListener;

import dagger.android.support.AndroidSupportInjection;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

public class ReadingFragment extends BaseFragment implements RecyclerDelegate<Feed> {
    private static final String TAG = "ReadingFragment";

    private static final String ARG_CATEGORY = "arg_category";

    @Inject
    ReadingRepository repository;

    private int currentPage = 1;
    private String category;
    private FeedsAdapter adapter;
    private List<ChannelEntity> channelList;
    private FragmentReadingBinding binding;
    private List<Feed> preFeeds = new ArrayList<>();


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


    private void fetchData() {
        final Observer observerFeed = new Observer<List<Feed>>() {
            @Override
            public void onSubscribe(Disposable d) {

            }


            @Override
            public void onNext(List<Feed> feeds) {
                Log.d(TAG, "onNext: ");
                preFeeds.addAll(feeds);
                adapter.setData(preFeeds);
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


        repository.loadChannel(category)
                .flatMap((Function<List<ChannelEntity>, ObservableSource<ChannelEntity>>)
                        channels -> {
                            channelList = channels;
                            return Observable.fromIterable(channels);
                        })
                .flatMap((Function<ChannelEntity, ObservableSource<List<Feed>>>)
                        channel -> repository.loadFeed(channel.id, currentPage))
                .subscribe(observerFeed);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_reading, container, false);
        adapter = new FeedsAdapter(new ArrayList<>(), this);
        EndlessOnScrollListener listener = new EndlessOnScrollListener(this);
        binding.rvReading.setAdapter(adapter);
        binding.rvReading.setHasFixedSize(true);
        binding.rvReading.addOnScrollListener(listener);
        binding.srlReading.setOnRefreshListener(() -> {
            currentPage = 1;
            preFeeds.clear();
            fetchData();
        });
        return binding.getRoot();
    }


    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        currentPage = 1;
        preFeeds.clear();
        fetchData();
    }


    @Override
    public void onItemClick(int position, Feed item) {
        Intent intent = FeedWebActivity.newIntent(this.getActivity(), item, false);
        startActivity(intent);
    }

    @Override
    public boolean onItemLongClick(int position, Feed item) {
        return false;
    }

    @Override
    public void onLoadMore() {
        currentPage = currentPage + 1;
        Observable.fromIterable(channelList)
                .flatMap((Function<ChannelEntity, ObservableSource<List<Feed>>>)
                        channel -> repository.loadFeed(channel.id, currentPage))
                .subscribe(new Observer<List<Feed>>() {
                    @Override
                    public void onSubscribe(Disposable d) {

                    }


                    @Override
                    public void onNext(List<Feed> feeds) {
                        Log.d(TAG, "onNext: ");
                        adapter.addData(feeds);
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
                });
    }
}
