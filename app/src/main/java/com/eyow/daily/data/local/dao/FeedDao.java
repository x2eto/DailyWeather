package com.eyow.daily.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;


import com.eyow.daily.data.remote.model.Feed;

import java.util.List;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/24 0024 13:44
 */
@Dao
public interface FeedDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insert(Feed feed);

    @Delete
    void delete(Feed feed);

    @Delete
    Single<Integer> deleteAll(List<Feed> feeds);

    @Update
    void update(Feed feed);

    @Query("SELECT * FROM Feed")
    Flowable<List<Feed>> getAll();

    @Query("SELECT * FROM Feed WHERE id  = :id")
    Flowable<Feed> getFeedById(String id);

    @Query("SELECT COUNT(*) FROM Feed")
    int count();
}
