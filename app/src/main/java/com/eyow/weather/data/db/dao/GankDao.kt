package com.eyow.weather.data.db.dao

import androidx.room.*
import com.eyow.weather.data.entity.Gank
import io.reactivex.Flowable


/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/11 0011 11:07
 *
 */
@Dao
interface GankDao {
    @Insert
    fun insert(gank: Gank)

    @Insert
    fun insertAll(ganks: List<Gank>)

    @Delete
    fun delete(gank: Gank)

    @Delete
    fun deleteAll(ganks: List<Gank>)

    @Update
    fun update(gank: Gank)

    @Query("SELECT * FROM gank")
    fun getAll(): Flowable<List<Gank>>

    @Query("SELECT * FROM gank WHERE _id  = :_id")
    fun getByUid(_id: Int): Gank

    @Query("SELECT COUNT(*) FROM gank")
    fun count(): Int
}