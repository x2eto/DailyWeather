package com.eyow.weather.data.entity;

/**
 * Created by lsl on 2017/1/23.
 */
public class NowWeatherViewModel {
    AqiEntity aqiEntity;
    BasicWeather basic;
    NowWeatherEntity nowWeather;

    String city;
    String updateAt;
    String condTxt;//天气情况
    String windDir;
    String tmp;// 温度
    String pm25;
    String qlty;


    public NowWeatherViewModel(HeWeather heWeather) {
        this.basic = heWeather.basic;
        this.nowWeather = heWeather.now;
        this.aqiEntity = heWeather.aqi;
    }


    public String getCity() {
        return basic.getCity();
    }


    public void setCity(String city) {
        this.city = city;
    }


    public String getUpdateAt() {
        return basic.getUpdate().getLoc();
    }


    public void setUpdateAt(String updateAt) {
        this.updateAt = updateAt;
    }


    public String getCondTxt() {
        return nowWeather.cond.txt;
    }


    public void setCondTxt(String condTxt) {
        this.condTxt = condTxt;
    }


    public String getWindDir() {
        return nowWeather.wind.dir;
    }


    public void setWindDir(String windDir) {
        this.windDir = windDir;
    }


    public String getTmp() {
        return String.format("%s℃",nowWeather.tmp);
    }


    public void setTmp(String tmp) {
        this.tmp = tmp;
    }


    public String getPm25() {
        return String.format("PM25:%s", aqiEntity.city.pm25);
    }


    public void setPm25(String pm25) {
        this.pm25 = pm25;
    }


    public String getQlty() {
        return String.format("空气质量：%s", aqiEntity.city.qlty);
    }


    public void setQlty(String qlty) {
        this.qlty = qlty;
    }
}
