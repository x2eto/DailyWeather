package com.eyow.weather.data.entity;

/**
 * File: AqiEntity
 * Description:
 * Created by eyow on 2017/4/22.
 */
public class AqiEntity {

    /**
     * city : {"aqi":"60","co":"0","no2":"14","o3":"95","pm10":"67","pm25":"15","qlty":"良","so2":"10"}
     */

    public CityEntity city;

    public static class CityEntity {
        /**
         * aqi : 60
         * co : 0
         * no2 : 14
         * o3 : 95
         * pm10 : 67
         * pm25 : 15
         * qlty : 良
         * so2 : 10
         */

        public String aqi;
        public String co;
        public String no2;
        public String o3;
        public String pm10;
        public String pm25;
        public String qlty;
        public String so2;
    }
}
