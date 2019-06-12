package com.eyow.weather.data.remote.model

/**
 * Created by lsl on 2017/1/22.
 */
class BasicWeather {

    /**
     * city : 青岛
     * cnty : 中国
     * id : CN101120201
     * lat : 36.088000
     * lon : 120.343000
     * prov : 山东
     * update : {"loc":"2016-08-30 11:52","utc":"2016-08-30 03:52"}
     */

    var city: String? = null
    var cnty: String? = null
    var id: String? = null
    var lat: String? = null
    var lon: String? = null
    var prov: String? = null
    var update: UpdateEntity? = null

    class UpdateEntity {
        /**
         * loc : 2016-08-30 11:52
         * utc : 2016-08-30 03:52
         */

        var loc: String? = null
        var utc: String? = null
    }
}
