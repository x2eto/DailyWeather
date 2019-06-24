package com.eyow.weather.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.eyow.weather.data.local.converter.DateConverter;
import com.eyow.weather.data.local.converter.StringListConverter;

import java.util.Date;
import java.util.List;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/24  11:06
 */
@Entity
public class UserEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String usrname;
    public String description;
    @TypeConverters(DateConverter.class)
    public Date createdAt;
    @TypeConverters(StringListConverter.class)
    public List<String> userCollections;
}
