package com.eyow.weather.data.local.converter;

import androidx.room.TypeConverter;

import com.eyow.weather.data.remote.model.Site;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/24 0024 13:37
 */
public class SiteConverter {

    @TypeConverter
    public Site fromString(String value) {
        Type type = new TypeToken<Site>() {}.getType();
        Site site = new Gson().fromJson(value, type);
        return site;
    }

    @TypeConverter
    public String fromSite(Site site) {
        return new Gson().toJson(site);
    }
}
