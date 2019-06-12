package com.eyow.weather.ui.picturedetail;


import com.eyow.weather.data.repository.PicturesRepository;
import com.eyow.weather.data.remote.model.UnSplash;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/**
 * Created by lsl on 2017/1/19.
 */
public class PicturePresenter implements PictureContract.Presenter {
    private final PictureContract.View mPictureView;
    private PicturesRepository repository;


    public PicturePresenter(PicturesRepository repository, PictureContract.View pictureView) {
        this.repository = repository;
        this.mPictureView = pictureView;
        mPictureView.setPresenter(this);
    }


    @Override
    public void loadPicture(String pictureId) {
        repository.getPicture(pictureId).subscribe(new Observer<UnSplash>() {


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
            public void onNext(UnSplash unsplash) {
                mPictureView.showPicture(unsplash);
            }


        });
    }


    @Override
    public void start() {

    }
}
