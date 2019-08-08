package com.eyow.daily.ui.home;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseFragment;
import com.eyow.daily.data.repository.OneRepository;
import com.eyow.daily.databinding.FragmentHomeBinding;
import com.google.gson.Gson;

import dagger.android.support.AndroidSupportInjection;

import javax.inject.Inject;

public class HomeFragment extends BaseFragment {
    private static final String TAG = "HomeFragment";

    @Inject
    Gson gson;
    @Inject
    OneRepository repository;
    FragmentHomeBinding binding;


    public static HomeFragment newInstance() {
        HomeFragment fragment = new HomeFragment();
        return fragment;
    }


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidSupportInjection.inject(this);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false);
        fetchData();
        return binding.getRoot();
    }


    private void fetchData() {
        repository.loadHomeData().subscribe(response -> {
                    Log.d(TAG, "accept: " + gson.toJson(response));
                    binding.setVm(response.body);
                }, throwable -> Log.d(TAG, "accept: " + throwable.getMessage()),
                () -> Log.d(TAG, "run: "));
    }
}
