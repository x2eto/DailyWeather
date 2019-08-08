package com.eyow.daily.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.eyow.daily.data.remote.model.OneBean;

import java.util.List;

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
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    Completable insert(OneBean one);

    @Delete
    void delete(OneBean one);

    @Delete
    Single<Integer> deleteAll(List<OneBean> list);

    /**
     *
     * @param date 2019-07-12
     * @return
     */
    @Query("SELECT * FROM OneBean WHERE date LIKE 'date%'")
    Flowable<OneBean> getDataByDate(String date);

    @Query("SELECT COUNT(*) FROM OneBean")
    int count();
}
