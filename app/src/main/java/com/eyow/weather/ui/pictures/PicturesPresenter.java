package com.eyow.weather.ui.pictures;

import android.util.Log;
import android.view.View;

import com.eyow.weather.data.remote.model.UnSplash;
import com.eyow.weather.data.repository.PicturesRepository;


/**
 * Created by lsl on 2016/12/24.
 */
public class PicturesPresenter implements PicturesContract.Presenter {
    private static final String TAG = "PicturesPresenter";
    private final PicturesContract.View mPicturesView;
    private PicturesRepository repository;


    public PicturesPresenter(PicturesRepository repository, PicturesContract.View picturesView) {
        this.repository = repository;
        this.mPicturesView = picturesView;
        mPicturesView.setPresenter(this);
    }


    @Override
    public void loadPictures(int page, int pageSize) {
        repository.getPictures(page, pageSize)
                .subscribe(unsplashs -> mPicturesView.showPictures(unsplashs),
                        e -> Log.e(TAG, "accept: " + e.getMessage()));
    }


    @Override
    public void start() {}


    @Override
    public void openPictureDetails(View view, UnSplash requestedUnsplash) {
        mPicturesView.showPictureDetailUi(view, requestedUnsplash);
    }

}
