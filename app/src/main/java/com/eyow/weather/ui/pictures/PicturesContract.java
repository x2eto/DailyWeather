package com.eyow.weather.ui.pictures;


import com.eyow.weather.base.BasePresenter;
import com.eyow.weather.base.BaseView;
import com.eyow.weather.data.remote.model.UnSplash;

/**
 * Created by slin on 2016/12/24.
 */
public interface PicturesContract {
    interface View extends BaseView<Presenter> {

        void showPictures(Object obj);

        void showPictureDetailUi(android.view.View view, UnSplash unsplash);
    }

    interface Presenter extends BasePresenter {
        void loadPictures(int page, int per_page);

        void openPictureDetails(android.view.View view, UnSplash unsplash);
    }
}
