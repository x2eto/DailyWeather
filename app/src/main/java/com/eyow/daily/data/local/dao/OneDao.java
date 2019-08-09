package com.eyow.daily.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.eyow.daily.data.remote.model.OneBean;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/8/8
 */
@Dao
public interface OneDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(OneBean one);

    @Delete
    void delete(OneBean one);

    /**
     * @param date 2019-07-12
     * @return
     */
    @Query("SELECT * FROM OneBean WHERE date LIKE '%' || :date || '%'")
    Flowable<OneBean> searchByDate(String date);
}
