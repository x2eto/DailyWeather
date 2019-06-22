package com.eyow.weather.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.eyow.weather.data.local.entity.ChannelEntity;
import io.reactivex.Flowable;
import java.util.List;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/21 0021 18:08
 */
@Dao
public interface ChannelDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(ChannelEntity channel);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ChannelEntity> channels);

    @Delete
    void delete(ChannelEntity channel);

    @Delete
    void deleteAll(List<ChannelEntity> channels);

    @Update
    void update(ChannelEntity channel);

    @Query("SELECT * FROM ChannelEntity")
    Flowable<List<ChannelEntity>> getAll();

    @Query("SELECT * FROM ChannelEntity WHERE id  = :id")
    Flowable<List<ChannelEntity>> getChannelsById(String id);

    @Query("SELECT COUNT(*) FROM ChannelEntity")
    int count();
}
