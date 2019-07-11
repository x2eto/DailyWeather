package com.eyow.daily.data.remote.api;


import com.eyow.daily.data.local.entity.CategoryEntity;
import com.eyow.daily.data.local.entity.ChannelEntity;
import com.eyow.daily.data.remote.model.Article;
import com.eyow.daily.data.remote.model.Feed;
import com.eyow.daily.data.remote.model.Picture;

import java.util.List;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Path;

/**
 * Created by sl on 2019/6/16.
 */
public interface PictureApi {
    @GET("api/xiandu/categories")
    Observable<List<CategoryEntity>> getReadCategories();

    @GET("api/xiandu/category/{category}")
    Observable<List<ChannelEntity>> getSubCategory(@Path("category") String category);

    @GET("api/xiandu/data/id/{id}/count/5/page/{page}")
    Observable<List<Feed>> getFeed(@Path("id") String id, @Path("page") int page);

    @GET("api/data/{type}/20/{page}")
    Observable<List<Picture>> getCategoryData(@Path("type") String type, @Path("page") int page);

}
