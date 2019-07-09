package com.eyow.weather.widget;

/**
 * Created by sl on 2019/7/1.
 */
public interface RecyclerDelegate<T> {
    void onItemClick(int position, T item);

    boolean onItemLongClick(int position, T item);

    void onLoadMore();
}
