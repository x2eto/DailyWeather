package com.eyow.weather.modules.picturedetail;


import com.eyow.weather.base.BasePresenter;
import com.eyow.weather.base.BaseView;
import com.eyow.weather.data.entity.UnSplash;

/**
 * Created by slin on 2016/12/24.
 */
public interface PictureContract {
    interface View extends BaseView<Presenter> {
        void showPicture(UnSplash unsplash);
    }

    interface Presenter extends BasePresenter {

        void loadPicture(String pictureId);
    }
}
