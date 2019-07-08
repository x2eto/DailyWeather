package com.eyow.daily.data.local.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.eyow.daily.data.remote.model.Article;

import java.util.List;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/8 0008
 */
@Dao
public interface ArticleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    Completable insert(Article article);

    @Delete
    void delete(Article article);

    @Delete
    Single<Integer> deleteAll(List<Article> feeds);

    @Update
    void update(Article article);

    @Query("SELECT * FROM Article")
    Flowable<List<Article>> getAll();

    @Query("SELECT * FROM Article WHERE id  = :id")
    Flowable<Article> getArticleById(String id);

    @Query("SELECT COUNT(*) FROM Article")
    int count();
}
