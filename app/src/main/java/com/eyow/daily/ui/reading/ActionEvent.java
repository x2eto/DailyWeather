package com.eyow.daily.ui.reading;


import com.eyow.daily.data.remote.model.Feed;

/**
 * Created by sl on 2019/6/22.
 */
public interface ActionEvent {
    void onItemClick(Feed feed);

    void onLoadMore();
}
