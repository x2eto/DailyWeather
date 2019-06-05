package com.eyow.weather.modules.gank;


import com.eyow.weather.data.repository.GankRepository;
import com.eyow.weather.data.entity.AndroidData;
import com.eyow.weather.data.entity.Gank;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/**
 * Created by slin on 2016/7/11.
 */
public class GankPresenter implements GankContract.Presenter {
    private static final String TAG = "GankPresenter";

    private final GankContract.View mGankView;
    private final GankRepository mWeathersRepository;


    public GankPresenter(GankRepository repository, GankContract.View gankView) {
        mGankView = gankView;
        mWeathersRepository = repository;
        mGankView.setPresenter(this);
    }


    @Override
    public void start() {
    }

    @Override
    public void loadData(int page) {

        mWeathersRepository.getAndroidData(page).subscribe(new Observer<AndroidData>() {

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
            public void onNext(AndroidData androidData) {
                if (androidData.getResults() != null) {
                    mGankView.showGank(androidData.getResults());
                }
            }
        });

    }


    @Override
    public void openGankDetails(Gank requestedGank) {
        mGankView.showGankDetailUi(requestedGank);
    }
}
