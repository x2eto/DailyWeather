package com.eyow.weather.data.local.converter;

import androidx.room.TypeConverter;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/21 0021 17:22
 */
public class NullStringConverter {
    @TypeConverter
    public static String fromNullToString(String value) {
        return (value == null) ? "" : value;
    }
}
