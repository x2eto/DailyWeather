package com.eyow.weather.data.remote.model;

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
        return basic != null ? basic.getCity() : null;
    }


    public void setCity(String city) {
        this.city = city;
    }


    public String getUpdateAt() {
        return basic != null ? basic.getUpdate().getLoc() : null;
    }


    public void setUpdateAt(String updateAt) {
        this.updateAt = updateAt;
    }


    public String getCondTxt() {
        return nowWeather != null ? nowWeather.cond.txt : null;
    }


    public void setCondTxt(String condTxt) {
        this.condTxt = condTxt;
    }


    public String getWindDir() {
        return nowWeather != null ? nowWeather.wind.dir : null;
    }


    public void setWindDir(String windDir) {
        this.windDir = windDir;
    }


    public String getTmp() {
        return String.format("%s℃", nowWeather != null ? nowWeather.tmp : "--");
    }


    public void setTmp(String tmp) {
        this.tmp = tmp;
    }


    public String getPm25() {
        return String.format("PM25:%s", aqiEntity != null && aqiEntity.city != null
                ? aqiEntity.city.pm25 : "--");
    }


    public void setPm25(String pm25) {
        this.pm25 = pm25;
    }


    public String getQlty() {
        return String.format("空气质量：%s", aqiEntity != null && aqiEntity.city != null
                ? aqiEntity.city.qlty : "--");
    }


    public void setQlty(String qlty) {
        this.qlty = qlty;
    }
}
