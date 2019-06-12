package com.eyow.weather.ui.weather;


import com.eyow.weather.base.BasePresenter;
import com.eyow.weather.base.BaseView;
import com.eyow.weather.data.remote.model.HeWeather;

/**
 * Created by slin on 2016/7/11.
 */
public interface WeatherContract {
    interface View extends BaseView<Presenter> {

        void showWeather(HeWeather weather);

        void showToastMsg(String msg);
    }

    interface Presenter extends BasePresenter {
        void loadWeather(String city);
    }
}
