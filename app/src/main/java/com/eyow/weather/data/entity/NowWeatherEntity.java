package com.eyow.weather.data.entity;

/**
 * File: NowWeatherEntity
 * Description:
 * Created by eyow on 2017/4/22.
 */
public class NowWeatherEntity {
    /**
     * cond : {"code":"100","txt":"晴"}
     * fl : 28
     * hum : 41
     * pcpn : 0
     * pres : 1005
     * tmp : 26
     * vis : 10
     * wind : {"deg":"330","dir":"西北风","sc":"6-7","spd":"34"}
     */

    public CondEntity cond;
    public String fl;
    public String hum;
    public String pcpn;
    public String pres;
    public String tmp;
    public String vis;
    public WindEntity wind;

    public static class CondEntity {
        /**
         * code : 100
         * txt : 晴
         */

        public String code;
        public String txt;
    }

    public static class WindEntity {
        /**
         * deg : 330
         * dir : 西北风
         * sc : 6-7
         * spd : 34
         */

        public String deg;
        public String dir;
        public String sc;
        public String spd;
    }
}
