package com.eyow.weather.ui.reading;

import com.eyow.weather.data.local.entity.CategoryEntity;
import com.eyow.weather.data.remote.model.Channel;
import com.eyow.weather.data.remote.model.Feed;
import com.eyow.weather.data.repository.ReadingRepository;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;

/**
 * Created by sl on 2019/6/16.
 */
public class ReadingPresenter implements ReadingContract.Presenter {

    private final ReadingContract.View mPicturesView;
    private ReadingRepository repository;


    public ReadingPresenter(ReadingRepository repository, ReadingContract.View picturesView) {
        mPicturesView = picturesView;
        this.repository = repository;
        mPicturesView.setPresenter(this);
    }


    @Override public void loadCategory() {
//        repository.loadCategory().subscribe(new Observer<List<CategoryEntity>>() {
//            @Override public void onSubscribe(Disposable d) {
//
//            }
//
//
//            @Override public void onNext(List<CategoryEntity> categories) {
//                mPicturesView.showCategory(categories);
//            }
//
//
//            @Override public void onError(Throwable e) {
//
//            }
//
//
//            @Override public void onComplete() {
//
//            }
//        });
    }


    @Override public void loadChannel(String category) {
//        repository.loadChannel(category).subscribe(new Observer<List<Channel>>() {
//            @Override public void onSubscribe(Disposable d) {
//
//            }
//
//
//            @Override public void onNext(List<Channel> channels) {
//                mPicturesView.showChannel(channels);
//            }
//
//
//            @Override public void onError(Throwable e) {
//
//            }
//
//
//            @Override public void onComplete() {
//
//            }
//        });
    }


    @Override public void loadFeed(String id, int page) {
        repository.loadFeed(id, page).subscribe(new Observer<List<Feed>>() {
            @Override public void onSubscribe(Disposable d) {

            }


            @Override public void onNext(List<Feed> feeds) {
                mPicturesView.showFeeds(feeds);
            }


            @Override public void onError(Throwable e) {

            }


            @Override public void onComplete() {

            }
        });
    }


    @Override public void start() {
        loadCategory();
    }
}
