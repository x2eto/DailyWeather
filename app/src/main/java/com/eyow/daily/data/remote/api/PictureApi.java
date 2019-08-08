package com.eyow.daily.data.remote.api;

import com.eyow.daily.data.remote.model.Picture;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.GET;
import retrofit2.http.Path;

/**
 * Created by sl on 2019/6/16.
 */
public interface PictureApi {

    @GET("api/data/福利/10/{page}")
    Observable<List<Picture>> getPictures( @Path("page") int page);
}
