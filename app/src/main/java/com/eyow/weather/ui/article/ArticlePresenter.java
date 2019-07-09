package com.eyow.weather.ui.article;


import com.eyow.weather.data.local.entity.GankEntity;
import com.eyow.weather.data.repository.ArticleRepository;

import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Created by slin on 2016/7/11.
 */
@Singleton
public class ArticlePresenter implements ArticleContract.Presenter {
    private static final String TAG = "ArticlePresenter";

    private ArticleContract.View mGankView;
    private final ArticleRepository mRepository;


    @Inject
    public ArticlePresenter(ArticleRepository repository) {
        this.mRepository = repository;
    }


    @Override
    public void start() { }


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
    public void takeView(ArticleContract.View view) {
        mGankView = view;
        mGankView.setPresenter(this);
    }
}
