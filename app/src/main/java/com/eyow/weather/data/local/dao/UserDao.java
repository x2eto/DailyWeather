package com.eyow.weather.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.eyow.weather.data.local.entity.UserEntity;

import io.reactivex.Flowable;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/24 0024 11:16
 */
@Dao
public interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(UserEntity user);

    @Delete
    void delete(UserEntity user);

    @Update
    void update(UserEntity user);

    @Query("SELECT * FROM UserEntity WHERE id  = :id")
    Flowable<UserEntity> getUserById(int id);

    @Query("SELECT COUNT(*) FROM UserEntity")
    int count();
}
