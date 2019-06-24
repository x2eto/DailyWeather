package com.eyow.weather.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.eyow.weather.data.remote.model.Feed;

import java.util.List;

import io.reactivex.Flowable;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/24 0024 13:44
 */
@Dao
public interface FeedDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Feed feed);

    @Delete
    void delete(Feed feed);

    @Update
    void update(Feed feed);

    @Query("SELECT * FROM Feed")
    Flowable<List<Feed>> getAll();

    @Query("SELECT * FROM Feed WHERE id  = :id")
    Flowable<Feed> getFeedById(String id);

    @Query("SELECT COUNT(*) FROM Feed")
    int count();
}
