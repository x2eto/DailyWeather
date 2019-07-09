package com.eyow.weather.ui.article;

import com.eyow.weather.base.BasePresenter;
import com.eyow.weather.base.BaseView;
import com.eyow.weather.data.local.entity.GankEntity;

import java.util.List;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/11 0011 15:20
 */
public class ArticleContract {
    interface View extends BaseView<Presenter> {
        void showGank(List<GankEntity> list);

        void showGankDetailUi(GankEntity gank);
    }

    interface Presenter extends BasePresenter {
        void loadData(int page);

        void openGankDetails(GankEntity gank);

        void takeView(ArticleContract.View view);
    }
}
