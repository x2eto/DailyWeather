package com.eyow.weather.data.remote.api;

import androidx.annotation.NonNull;


import com.eyow.weather.data.remote.model.RadomPicture;
import com.eyow.weather.data.remote.model.UnSplash;

import java.util.List;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;


/**
 * Created by lsl on 2016/12/26.
 */
public interface UnsplashApi {

    @GET("/photos/random")
    Observable<RadomPicture> getRandomPic(
            @NonNull @Query("client_id") String clientId);

    @GET("/photos")
    Observable<List<UnSplash>> getPictures(
            @NonNull @Query("client_id") String clientId,
            @Query("page") int page,
            @Query("per_page") int per_page);

    @GET("/photos/{id}")
    Observable<UnSplash> getPicture(
            @Path("id") String pictureId, @NonNull @Query("client_id") String clientId);
}
