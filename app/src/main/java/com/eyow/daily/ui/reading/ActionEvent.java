package com.eyow.daily.ui.reading;


/**
 * Created by sl on 2019/6/22.
 */
public interface ActionEvent<T> {
    void onItemClick(T item);

    void onLoadMore();
}
