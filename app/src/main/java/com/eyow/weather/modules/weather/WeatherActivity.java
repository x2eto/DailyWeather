package com.eyow.weather.modules.weather;

import androidx.databinding.DataBindingUtil;
import android.os.Bundle;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.data.repository.WeathersRepository;
import com.eyow.weather.databinding.ActivityWeatherBinding;
import com.eyow.weather.utils.ActivityUtils;


/**
 * 天气
 */
public class WeatherActivity extends BaseActivity {

    private WeatherPresenter mWeatherPresenter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityWeatherBinding binding = DataBindingUtil.setContentView(this, R.layout.activity_weather);
        bindToolbar(binding.toolbar);

        WeatherFragment fragment = (WeatherFragment) getSupportFragmentManager().findFragmentById(R.id.contentFrame);
        if (fragment == null) {
            // Create the fragment
            fragment = WeatherFragment.newInstance();
            ActivityUtils.addFragmentToActivity(
                    getSupportFragmentManager(), fragment, R.id.contentFrame);
        }
        mWeatherPresenter = new WeatherPresenter(new WeathersRepository(), fragment);
        fragment.setPresenter(mWeatherPresenter);
    }


    @Override
    public boolean canBack() {
        return true;
    }
}
