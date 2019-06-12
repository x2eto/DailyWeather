package com.eyow.weather.data.local.dao

import androidx.room.*
import com.eyow.weather.data.local.entity.GankEntity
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
    fun insert(gank: GankEntity)

    @Insert
    fun insertAll(ganks: List<GankEntity>)

    @Delete
    fun delete(gank: GankEntity)

    @Delete
    fun deleteAll(ganks: List<GankEntity>)

    @Update
    fun update(gank: GankEntity)

    @Query("SELECT * FROM gank")
    fun getAll(): Flowable<List<GankEntity>>

    @Query("SELECT * FROM gank WHERE _id  = :_id")
    fun getByUid(_id: Int): GankEntity

    @Query("SELECT COUNT(*) FROM gank")
    fun count(): Int
}