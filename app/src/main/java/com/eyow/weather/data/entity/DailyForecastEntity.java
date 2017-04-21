package com.eyow.weather.data.entity;

import com.google.gson.annotations.SerializedName;

/**
 * File: DailyForecastEntity
 * Description:
 * Created by eyow on 2017/4/22.
 */
public class DailyForecastEntity {

    /**
     * astro : {"mr":"03:09","ms":"17:06","sr":"05:28","ss":"18:29"}
     * cond : {"code_d":"100","code_n":"100","txt_d":"晴","txt_n":"晴"}
     * date : 2016-08-30
     * hum : 45
     * pcpn : 0.0
     * pop : 8
     * pres : 1005
     * tmp : {"max":"29","min":"22"}
     * vis : 10
     * wind : {"deg":"339","dir":"北风","sc":"4-5","spd":"24"}
     */

    public AstroEntity astro;
    public CondEntityX cond;
    public String date;
    public String hum;
    public String pcpn;
    public String pop;
    public String pres;
    public TmpEntity tmp;
    public String vis;
    public WindEntityX wind;


    public AstroEntity getAstro() {
        return astro;
    }


    public void setAstro(AstroEntity astro) {
        this.astro = astro;
    }


    public static class AstroEntity {
        /**
         * mr : 03:09
         * ms : 17:06
         * sr : 05:28
         * ss : 18:29
         */

        public String mr;
        public String ms;
        public String sr;
        public String ss;


        public String getMr() {
            return mr;
        }


        public void setMr(String mr) {
            this.mr = mr;
        }


        public String getMs() {
            return ms;
        }


        public void setMs(String ms) {
            this.ms = ms;
        }


        public String getSr() {
            return sr;
        }


        public void setSr(String sr) {
            this.sr = sr;
        }


        public String getSs() {
            return ss;
        }


        public void setSs(String ss) {
            this.ss = ss;
        }
    }

    public static class CondEntityX {
        /**
         * code_d : 100
         * code_n : 100
         * txt_d : 晴
         * txt_n : 晴
         */

        @SerializedName("code_d")
        public String coded;
        @SerializedName("code_n")
        public String coden;
        @SerializedName("txtd")
        public String txtd;
        @SerializedName("txtn")
        public String txtn;


        public String getCoded() {
            return coded;
        }


        public void setCoded(String coded) {
            this.coded = coded;
        }


        public String getCoden() {
            return coden;
        }


        public void setCoden(String coden) {
            this.coden = coden;
        }


        public String getTxtd() {
            return txtd;
        }


        public void setTxtd(String txtd) {
            this.txtd = txtd;
        }


        public String getTxtn() {
            return txtn;
        }


        public void setTxtn(String txtn) {
            this.txtn = txtn;
        }
    }

    public static class TmpEntity {
        /**
         * max : 29
         * min : 22
         */

        public String max;
        public String min;


        public String getMax() {
            return max;
        }


        public void setMax(String max) {
            this.max = max;
        }


        public String getMin() {
            return min;
        }


        public void setMin(String min) {
            this.min = min;
        }
    }

    public static class WindEntityX {
        /**
         * deg : 339
         * dir : 北风
         * sc : 4-5
         * spd : 24
         */

        public String deg;
        public String dir;
        public String sc;
        public String spd;


        public String getDeg() {
            return deg;
        }


        public void setDeg(String deg) {
            this.deg = deg;
        }


        public String getDir() {
            return dir;
        }


        public void setDir(String dir) {
            this.dir = dir;
        }


        public String getSc() {
            return sc;
        }


        public void setSc(String sc) {
            this.sc = sc;
        }


        public String getSpd() {
            return spd;
        }


        public void setSpd(String spd) {
            this.spd = spd;
        }
    }
}
