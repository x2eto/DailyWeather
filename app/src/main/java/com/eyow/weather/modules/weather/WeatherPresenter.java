package com.eyow.weather.modules.weather;


import com.eyow.weather.data.WeathersRepository;
import com.eyow.weather.data.entity.HeWeather;
import com.eyow.weather.data.entity.HeWeathers;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/**
 * Created by slin on 2016/7/11.
 */
public class WeatherPresenter implements WeatherContract.Presenter {
    private static final String TAG = "WeatherPresenter";

    private final WeatherContract.View mWeathersView;
    private final WeathersRepository mWeathersRepository;


    public WeatherPresenter(WeathersRepository repository, WeatherContract.View weathersView) {
        mWeathersView = weathersView;
        mWeathersRepository = repository;
        mWeathersView.setPresenter(this);
    }


    @Override
    public void start() {
        loadWeather("hangzhou");
    }


    @Override
    public void loadWeather(String city) {
        // 和风天气
        mWeathersRepository.getHeWeather(city).subscribe(new Observer<HeWeathers>() {


            @Override
            public void onError(Throwable e) {

            }

            @Override
            public void onComplete() {

            }


            @Override
            public void onSubscribe(Disposable d) {

            }

            @Override
            public void onNext(HeWeathers weather) {
                HeWeather heWeather = weather.HeWeather5.get(0);
                if (heWeather != null) {
                    mWeathersView.showWeather(heWeather);
                }
            }
        });
    }
}
