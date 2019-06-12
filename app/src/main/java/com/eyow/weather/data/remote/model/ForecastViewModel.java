package com.eyow.weather.data.remote.model;

/**
 * Created by lsl on 2017/1/23.
 * @desc 预报天气
 */
public class ForecastViewModel {

    DailyForecastEntity forecast;

    String date;// 日期
    String txtd;// 白天天气
    String tmpMax;
    String tmpMin;
    String windDir;
    String windSc;


    public ForecastViewModel(DailyForecastEntity forecast) {
        this.forecast = forecast;
    }


    public DailyForecastEntity getForecast() {
        return forecast;
    }


    public void setForecast(DailyForecastEntity forecast) {
        this.forecast = forecast;
    }


    public String getDate() {
        return forecast.date;
    }


    public void setDate(String date) {
        this.date = date;
    }


    public String getTxtd() {
        return forecast.cond.txtd;
    }


    public void setTxtd(String txtd) {
        this.txtd = txtd;
    }


    public String getTmpMax() {
        return forecast.tmp.getMax();
    }


    public void setTmpMax(String tmpMax) {
        this.tmpMax = tmpMax;
    }


    public String getTmpMin() {
        return forecast.tmp.getMin();
    }


    public void setTmpMin(String tmpMin) {
        this.tmpMin = tmpMin;
    }


    public String getWindDir() {
        return forecast.wind.dir;
    }


    public void setWindDir(String windDir) {
        this.windDir = windDir;
    }


    public String getWindSc() {
        return forecast.wind.sc;
    }


    public void setWindSc(String windSc) {
        this.windSc = windSc;
    }


    public String getWind() {
        return String.format("%s %s", getWindDir(), getWindSc());
    }


    public String getTmp() {
        return String.format("%s~%s℃", getTmpMin(), getTmpMax());
    }
}
