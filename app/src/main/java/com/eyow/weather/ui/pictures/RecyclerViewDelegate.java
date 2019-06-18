package com.eyow.weather.ui.pictures;

import com.eyow.weather.data.remote.model.Feed;

/**
 * Created by sl on 2019/6/18.
 */
public interface RecyclerViewDelegate {
    void onItemClick(Feed feed);

    void onLoadMore();
}
