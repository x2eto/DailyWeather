package com.eyow.weather.data.remote.model;

/**
 * Created by sl on 2019/6/16.
 */
public class Feed {

    /**
     * _id : 5d05f7049d21227b2c52216f
     * content : 代理
     * cover : null
     * crawled : 1560671178859
     * created_at : 2019-06-16T08:00:04.854Z
     * deleted : false
     * published_at : 2019-06-16T07:36:17.0Z
     * raw : }
     * site : {"cat_cn":"趣味软件/游戏","cat_en":"apps","desc":"分享免费、小巧、实用、有趣、绿色的软件","feed_id":"feed/http://feed.appinn
     * .com/","icon":"http://ww3.sinaimg.cn/large/0066P23Wjw1f7efqelrh4j30300300si.jpg","id":"appinn","name":"小众软件",
     * "subscribers":43451,"type":"rss","url":"http://www.appinn.com"}
     * title : Travlr – 你去过哪些国家？飞过哪？还要去哪里？旅行记录[iPhone/iPad]
     * uid : g5UbvAENJbe6NMi2kOPm/N1NWkE6lp2jm+xoe449DjU=_16b5f40506b:5727dc:5aad3566
     * url : https://www.appinn.com/travlr-for-iphone/
     */

    public String _id;
    public String content;
    public Object cover;
    public long crawled;
    public String created_at;
    public boolean deleted;
    public String published_at;
    public String raw;
    public SiteBean site;
    public String title;
    public String uid;
    public String url;

    public static class SiteBean {
        /**
         * cat_cn : 趣味软件/游戏
         * cat_en : apps
         * desc : 分享免费、小巧、实用、有趣、绿色的软件
         * feed_id : feed/http://feed.appinn.com/
         * icon : http://ww3.sinaimg.cn/large/0066P23Wjw1f7efqelrh4j30300300si.jpg
         * id : appinn
         * name : 小众软件
         * subscribers : 43451
         * type : rss
         * url : http://www.appinn.com
         */

        public String cat_cn;
        public String cat_en;
        public String desc;
        public String feed_id;
        public String icon;
        public String id;
        public String name;
        public int subscribers;
        public String type;
        public String url;
    }
}
