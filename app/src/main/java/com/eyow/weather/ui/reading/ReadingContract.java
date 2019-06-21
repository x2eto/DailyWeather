package com.eyow.weather.ui.reading;

import com.eyow.weather.base.BasePresenter;
import com.eyow.weather.base.BaseView;
import com.eyow.weather.data.local.entity.CategoryEntity;
import com.eyow.weather.data.local.entity.ChannelEntity;
import com.eyow.weather.data.remote.model.Feed;
import java.util.List;

/**
 * Created by sl on 2019/6/16.
 */
public interface ReadingContract {
    interface View extends BaseView<ReadingContract.Presenter> {

        void showCategory(List<CategoryEntity> categories);

        void showChannel(List<ChannelEntity> channel);

        void showFeeds(List<Feed> feeds);
    }

    interface Presenter extends BasePresenter {
        void loadCategory();

        void loadChannel(String category);

        void loadFeed(String id, int page);
    }
}
