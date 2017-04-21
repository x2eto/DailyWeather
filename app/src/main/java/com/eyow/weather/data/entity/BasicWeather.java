package com.eyow.weather.data.entity;

/**
 * File: BasicWeather
 * Description:
 * Created by eyow on 2017/4/22.
 */
public class BasicWeather {

    /**
     * city : 青岛
     * cnty : 中国
     * id : CN101120201
     * lat : 36.088000
     * lon : 120.343000
     * prov : 山东
     * update : {"loc":"2016-08-30 11:52","utc":"2016-08-30 03:52"}
     */

    public String city;
    public String cnty;
    public String id;
    public String lat;
    public String lon;
    public String prov;
    public UpdateEntity update;

    public static class UpdateEntity {
        /**
         * loc : 2016-08-30 11:52
         * utc : 2016-08-30 03:52
         */

        public String loc;
        public String utc;
    }
}
