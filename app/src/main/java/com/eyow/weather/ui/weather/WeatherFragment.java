package com.eyow.weather.ui.weather;

import androidx.databinding.DataBindingUtil;
import android.os.Bundle;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseFragment;
import com.eyow.weather.data.remote.model.HeWeather;
import com.eyow.weather.databinding.FragmentWeatherBinding;


/**
 * 天气
 */
public class WeatherFragment extends BaseFragment implements WeatherContract.View, SwipeRefreshLayout.OnRefreshListener {
    private static final String TAG = "WeatherFragment";
    private RecyclerView recyclerView;
    private HeWeatherAdapter mWeatherAdapter;
    private WeatherContract.Presenter mPresenter;
    private FragmentWeatherBinding binding;


    public WeatherFragment() {
        // Required empty public constructor
    }


    public static WeatherFragment newInstance() {return new WeatherFragment();}


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_weather, container, false);
        recyclerView = binding.listLayoutRl;
        binding.listLayoutSrl.setOnRefreshListener(this);

        setupAdapter();

        return binding.getRoot();
    }


    @Override
    public void onResume() {
        super.onResume();
        mPresenter.start();
    }


    private void setupAdapter() {
        mWeatherAdapter = new HeWeatherAdapter();
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(mWeatherAdapter);
    }


    @Override
    public void setPresenter(WeatherContract.Presenter presenter) {
        mPresenter = presenter;
    }


    @Override
    public void showWeather(HeWeather weather) {
        mWeatherAdapter.setData(weather);
        if (binding.listLayoutSrl.isRefreshing()) {
            binding.listLayoutSrl.setRefreshing(false);
        }
    }


    @Override
    public void showToastMsg(String msg) {
        Toast.makeText(getActivity(), "" + msg, Toast.LENGTH_SHORT).show();
    }


    @Override
    public void onRefresh() {
        mPresenter.start();
        binding.listLayoutSrl.setRefreshing(true);
    }
}
