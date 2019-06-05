package com.eyow.weather.modules.gank


import com.eyow.weather.base.BasePresenter
import com.eyow.weather.base.BaseView
import com.eyow.weather.data.entity.Gank

/**
 * Created by lsl on 2017/1/3.
 */
class GankContract {
    internal interface View : BaseView<Presenter> {
        fun showGank(list: List<Gank>)

        fun showGankDetailUi(gank: Gank)
    }

    internal interface Presenter : BasePresenter {
        fun loadData(page: Int)

        fun openGankDetails(gank: Gank)
    }
}
