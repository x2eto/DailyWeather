package com.eyow.weather.modules.gank;

import com.eyow.weather.base.BasePresenter;
import com.eyow.weather.base.BaseView;
import com.eyow.weather.data.entity.Gank;

import java.util.List;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/11 0011 15:20
 */
public class GankContract {
    interface View extends BaseView<Presenter> {
        void showGank(List<Gank> list);

        void showGankDetailUi(Gank gank);
    }

    interface Presenter extends BasePresenter {
        void loadData(int page);

        void openGankDetails(Gank gank);
    }
}
