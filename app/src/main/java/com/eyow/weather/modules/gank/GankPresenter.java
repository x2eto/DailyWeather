package com.eyow.weather.modules.gank;


import com.eyow.weather.data.db.AppDatabase;
import com.eyow.weather.data.model.AndroidData;
import com.eyow.weather.data.db.entity.GankEntity;
import com.eyow.weather.data.repository.GankRepository;

import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/**
 * Created by slin on 2016/7/11.
 */
public class GankPresenter implements GankContract.Presenter {
    private static final String TAG = "GankPresenter";

    private AppDatabase database;
    private final GankContract.View mGankView;
    private final GankRepository mWeathersRepository;


    public GankPresenter(GankRepository repository, GankContract.View gankView, AppDatabase db) {
        database = db;
        mGankView = gankView;
        mWeathersRepository = repository;
        mGankView.setPresenter(this);
    }


    @Override
    public void start() {
    }

    private void networkSource(int page) {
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
                    database.insertData(androidData.getResults());
                }
            }
        });
    }

    @Override
    public void loadData(int page) {
        getLocalAndroid(page);
    }


    public void getLocalAndroid(int page) {
        database.loadGanks()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(ganks -> {
                    if (ganks == null || ganks.isEmpty()) {
                        // TODO 网络加载
                        networkSource(page);
                    } else {
                        mGankView.showGank(ganks);
                    }
                }, throwable -> {
                    // TODO 网络加载
                    networkSource(page);
                });
    }

    @Override
    public void openGankDetails(GankEntity requestedGank) {
        mGankView.showGankDetailUi(requestedGank);
    }
}
