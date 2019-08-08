package com.eyow.daily.ui.picture;


import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseFragment;
import com.eyow.daily.data.remote.model.Picture;
import com.eyow.daily.data.repository.PictureRepository;
import com.eyow.daily.databinding.FragmentPictureBinding;
import com.eyow.daily.widget.EndlessOnScrollListener;
import com.eyow.daily.widget.RecyclerDelegate;
import com.google.gson.Gson;

import java.util.ArrayList;

import javax.inject.Inject;

import dagger.android.support.AndroidSupportInjection;


public class PictureFragment extends BaseFragment implements RecyclerDelegate<Picture> {

    private static final String TAG = "PictureFragment";

    private static final int INITIAL_PAGE = 1;

    @Inject
    PictureRepository repository;
    @Inject
    Gson gson;

    private int currentPage = 1;
    private PictureAdapter adapter;
    private FragmentPictureBinding binding;

    public static PictureFragment newInstance() {
        PictureFragment fragment = new PictureFragment();
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidSupportInjection.inject(this);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_picture, container, false);
        initView();
        return binding.getRoot();
    }

    private void initView() {
        adapter = new PictureAdapter(new ArrayList<>(), this);
        EndlessOnScrollListener listener = new EndlessOnScrollListener(this);
        binding.rvPicture.setAdapter(adapter);
        binding.rvPicture.setHasFixedSize(true);
        binding.rvPicture.addOnScrollListener(listener);
        binding.srlPicture.setOnRefreshListener(() -> {
            fetchData(INITIAL_PAGE, false);
        });
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        fetchData(INITIAL_PAGE, false);
    }

    private void fetchData(int pageNumber, boolean isLoadMore) {
        currentPage = pageNumber;
        repository.loadPictures(pageNumber)
                .subscribe(pictures -> {
                    Log.d(TAG, "onNext: " + gson.toJson(pictures));
                    if (isLoadMore) {
                        adapter.addData(pictures);
                    } else {
                        adapter.setData(pictures);
                    }
                }, throwable -> {
                    if (binding.srlPicture.isRefreshing()) {
                        binding.srlPicture.setRefreshing(false);
                    }
                }, () -> {
                    if (binding.srlPicture.isRefreshing()) {
                        binding.srlPicture.setRefreshing(false);
                    }
                });
    }


    @Override
    public void onItemClick(int position, Picture item) {

    }


    @Override
    public boolean onItemLongClick(int position, Picture item) {
        return false;
    }


    @Override
    public void onLoadMore() {
        if (!binding.srlPicture.isRefreshing()) {
            fetchData(currentPage + 1, true);
        }
    }
}
