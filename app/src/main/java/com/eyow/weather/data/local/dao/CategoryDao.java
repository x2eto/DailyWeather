package com.eyow.weather.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;
import com.eyow.weather.data.local.entity.CategoryEntity;
import io.reactivex.Flowable;
import java.util.List;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/21 0021 16:54
 */
@Dao
public interface CategoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(CategoryEntity category);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<CategoryEntity> categories);

    @Delete
    void delete(CategoryEntity category);

    @Delete
    void deleteAll(List<CategoryEntity> categories);

    @Update
    void update(CategoryEntity category);

    @Query("SELECT * FROM CategoryEntity")
    Flowable<List<CategoryEntity>> getAll();

    @Query("SELECT * FROM CategoryEntity WHERE id  = :id")
    CategoryEntity getByUid(int id);

    @Query("SELECT COUNT(*) FROM CategoryEntity")
    int count();
}
