package com.eyow.weather.data.model

import com.eyow.weather.data.db.entity.GankEntity

/**
 * Created by lsl on 2017/1/6.
 */
class AndroidData : BaseGank() {
    var results: List<GankEntity>? = null
}
