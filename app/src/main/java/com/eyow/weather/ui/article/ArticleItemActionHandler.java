package com.eyow.weather.ui.article;


import com.eyow.weather.data.local.entity.GankEntity;

/**
 * Created by lsl on 2017/1/11.
 *
 * @ 无额外逻辑，可去除，直接用Presenter
 */
public class ArticleItemActionHandler {
    private ArticleContract.Presenter mListener;


    public ArticleItemActionHandler(ArticleContract.Presenter listener) {
        mListener = listener;
    }


    /**
     * Called by the Data Binding library when the row is clicked.
     */
    public void gankClicked(GankEntity gank) {
        mListener.openGankDetails(gank);
    }
}
