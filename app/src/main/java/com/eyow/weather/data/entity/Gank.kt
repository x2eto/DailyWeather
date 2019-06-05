package com.eyow.weather.data.entity

/**
 * Created by lsl on 2017/1/3.
 */
class Gank {
    /**
     * _id : 56cc6d23421aa95caa707c52
     * createdAt : 2015-08-07T01:21:06.112Z
     * desc : 8.7——（1）
     * publishedAt : 2015-08-07T03:57:47.310Z
     * type : 福利
     * url : http://ww2.sinaimg.cn/large/7a8aed7bgw1eutscfcqtcj20dw0i0q4l.jpg
     * used : true
     * who : 张涵宇
     * images : ["http://img.gank.io/ba845fe1-c66b-41a2-a791-bfeaeaa354f7","http://img.gank
     * .io/c2bc3704-07ba-47f8-912c-7db44810afbe"]
     * source : chrome
     */

    var _id: String? = null
    var createdAt: String? = null
    var desc: String? = null
    var publishedAt: String? = null
    var type: String? = null
    var url: String? = null
    var used: Boolean = false
    var who: String? = null
    var source: String? = null
    var images: List<String>? = null


    fun publishedTime(): CharSequence {
        return publishedAt!!.subSequence(0, 10)
    }

}
