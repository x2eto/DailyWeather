package com.eyow.daily.data.repository;

import com.eyow.daily.data.local.AppDatabase;
import com.eyow.daily.data.remote.api.PictureApi;
import com.eyow.daily.data.remote.model.Picture;
import com.eyow.daily.utils.ResponseTypeAdapterFactory;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.eyow.daily.Constants.XIANDU_BASE_URL;

/**
 * Created by sl on 2019/6/16.
 */
@Singleton
public class PictureRepository {

    private PictureApi pictureService;
    private AppDatabase db;

    public static final Gson GSON = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd'T'HH:mm:ssZ")
            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
            .registerTypeAdapterFactory(new ResponseTypeAdapterFactory())
            .create();


    @Inject
    public PictureRepository(AppDatabase db, OkHttpClient okHttpClient) {
        this.db = db;
        pictureService = new Retrofit.Builder()
                .client(okHttpClient)
                .baseUrl(XIANDU_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create(GSON))
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .build().create(PictureApi.class);
    }


    public Observable<List<Picture>> loadPictures(int page) {
        return pictureService.getPictures(page)
                             .subscribeOn(Schedulers.io())
                             .observeOn(AndroidSchedulers.mainThread());
    }
}
