package com.eyow.daily.ui.home;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseFragment;
import com.eyow.daily.data.remote.model.OneBean;
import com.eyow.daily.data.repository.OneRepository;
import com.eyow.daily.databinding.FragmentHomeBinding;
import com.eyow.daily.utils.SharedPrefUtil;
import com.google.gson.Gson;

import java.text.SimpleDateFormat;
import java.util.Date;

import dagger.android.support.AndroidSupportInjection;

import javax.inject.Inject;

public class HomeFragment extends BaseFragment {
    private static final String TAG = "HomeFragment";
    private static final String SP_KEY = "2019-08-09";

    @Inject
    Gson gson;
    @Inject
    OneRepository repository;
    @Inject
    SharedPrefUtil spUtil;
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
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String dateKey = format.format(new Date());
        OneBean bean = spUtil.getObject(dateKey, OneBean.class);
        if (bean != null) {
            binding.setVm(bean);
        } else {
            repository.loadHomeData().subscribe(response -> {
                        Log.d(TAG, "accept: " + gson.toJson(response));
                        spUtil.setObject(dateKey, response.body);
                        binding.setVm(response.body);
                    }, throwable -> Log.d(TAG, "error: " + throwable.getMessage()),
                    () -> Log.d(TAG, "complete"));
        }
//        repository.fetchHomeData("2019-08-09").subscribe(resource -> {
//            Log.d(TAG, "accept: " + gson.toJson(resource));
//            if (resource.isLoaded()) {
//                binding.setVm(resource.data);
//            }
//        });

    }
}
