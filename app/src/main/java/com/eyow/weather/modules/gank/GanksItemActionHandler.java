package com.eyow.weather.modules.gank;


import com.eyow.weather.data.db.entity.GankEntity;

/**
 * Created by lsl on 2017/1/11.
 *
 * @ 无额外逻辑，可去除，直接用Presenter
 */
public class GanksItemActionHandler {
    private GankContract.Presenter mListener;


    public GanksItemActionHandler(GankContract.Presenter listener) {
        mListener = listener;
    }


    /**
     * Called by the Data Binding library when the row is clicked.
     */
    public void gankClicked(GankEntity gank) {
        mListener.openGankDetails(gank);
    }
}
