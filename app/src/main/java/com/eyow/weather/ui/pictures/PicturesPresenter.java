package com.eyow.weather.ui.pictures;

import android.view.View;

import com.eyow.weather.data.repository.PicturesRepository;
import com.eyow.weather.data.remote.model.UnSplash;

import java.util.List;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;


/**
 * Created by lsl on 2016/12/24.
 */
public class PicturesPresenter implements PicturesContract.Presenter {

    private final PicturesContract.View mPicturesView;
    private PicturesRepository repository;


    public PicturesPresenter(PicturesRepository repository, PicturesContract.View picturesView) {
        this.repository = repository;
        this.mPicturesView = picturesView;
        mPicturesView.setPresenter(this);
    }


    @Override
    public void loadPictures(int page, int pageSize) {
        repository.getPictures(page, pageSize).subscribe(new Observer<List<UnSplash>>() {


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
            public void onNext(List<UnSplash> unsplashs) {
                mPicturesView.showPictures(unsplashs);
            }
        });
    }


    @Override
    public void start() {}


    @Override
    public void openPictureDetails(View view, UnSplash requestedUnsplash) {
        mPicturesView.showPictureDetailUi(view, requestedUnsplash);
    }

}
