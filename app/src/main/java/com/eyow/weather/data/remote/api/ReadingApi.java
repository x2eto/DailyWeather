package com.eyow.weather.data.remote.api;

import com.eyow.weather.data.local.entity.CategoryEntity;
import com.eyow.weather.data.local.entity.ChannelEntity;
import com.eyow.weather.data.remote.model.Feed;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.GET;
import retrofit2.http.Path;

/**
 * Created by sl on 2019/6/16.
 */
public interface ReadingApi {
    @GET("api/xiandu/categories")
    Observable<List<CategoryEntity>> getReadCategories();

    @GET("api/xiandu/category/{category}")
    Observable<List<ChannelEntity>> getSubCategory(@Path("category") String category);

    @GET("api/xiandu/data/id/{id}/count/20/page/{page}")
    Observable<List<Feed>> getFeed(@Path("id") String id, @Path("page") int page);
}
