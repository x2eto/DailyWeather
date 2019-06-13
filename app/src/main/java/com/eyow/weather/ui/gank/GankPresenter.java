package com.eyow.weather.ui.gank;


import com.eyow.weather.data.local.entity.GankEntity;
import com.eyow.weather.data.repository.GankRepository;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Created by slin on 2016/7/11.
 */
@Singleton
public class GankPresenter implements GankContract.Presenter {
    private static final String TAG = "GankPresenter";

    private GankContract.View mGankView;
    private final GankRepository mRepository;


    @Inject
    public GankPresenter(GankRepository repository) {
        this.mRepository = repository;
    }


    @Override
    public void start() {
    }


    @Override
    public void loadData(int page) {
        mRepository.getAndroid(page)
                .subscribe(resource -> {
                    if (resource.isLoaded()) {
                        mGankView.showGank(resource.data);
                    }
                });
    }

    @Override
    public void openGankDetails(GankEntity requestedGank) {
        mGankView.showGankDetailUi(requestedGank);
    }

    @Override
    public void takeView(GankContract.View view) {
        mGankView = view;
        mGankView.setPresenter(this);
    }
}
