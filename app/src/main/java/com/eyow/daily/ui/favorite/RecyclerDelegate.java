package com.eyow.daily.ui.favorite;

import com.eyow.daily.data.remote.model.Feed;

/**
 * Created by sl on 2019/7/1.
 */
public interface RecyclerDelegate {
    void onItemClick(int position, Feed feed);

    boolean onItemLongClick(int position, Feed feed);
}
