package com.eyow.daily.data.remote.model;

import com.google.gson.annotations.SerializedName;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/12 0012
 */
public class OneResponse {

    /**
     * ResultCode : 1
     * ErrCode : OK
     * Body : {"id":5183,"vol":"VOL.2470","img_url":"http://image.wufazhuce.com/FhEEUHSScv6fZC4NQExs0kT25QAu",
     * "img_author":"Vidar
     * Nordli Mathisen","img_kind":"摄影","date":"2019-07-12 06:00:00","url":"http://m.wufazhuce.com/one/2505",
     * "word":"人生啊，如果尝过一回痛快淋漓的风景，写过一篇杜鹃啼血的文章，与一个赏心悦目的人错肩，也就足够了。","word_from":"《私房书》","word_id":2505}
     */

    @SerializedName("ResultCode")
    public int resultCode;
    @SerializedName("ErrCode")
    public String errCode;
    @SerializedName("Body")
    public OneBean body;
}
