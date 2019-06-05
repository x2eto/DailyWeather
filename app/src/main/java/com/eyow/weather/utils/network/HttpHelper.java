package com.eyow.weather.utils.network;

import android.content.Context;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import okhttp3.Cache;
import okhttp3.CacheControl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Created by lsl on 2016/10/20.
 */

public class HttpHelper {
	public static final String BASE_URL ="http://apis.baidu.com/";

	private static final int DEFAULT_TIMEOUT = 30;
	private HashMap<String, Object> mServiceMap;
	private Context mContext;


	public HttpHelper(Context context) {
		//Map used to store RetrofitService
		mServiceMap = new HashMap<>();
		this.mContext = context;
	}


	@SuppressWarnings("unchecked")
	public <S> S getService(Class<S> serviceClass) {
		if (mServiceMap.containsKey(serviceClass.getName())) {
			return (S) mServiceMap.get(serviceClass.getName());
		} else {
			Object obj = createService(serviceClass);
			mServiceMap.put(serviceClass.getName(), obj);
			return (S) obj;
		}
	}


	@SuppressWarnings("unchecked")
	public <S> S getService(Class<S> serviceClass, OkHttpClient client) {
		if (mServiceMap.containsKey(serviceClass.getName())) {
			return (S) mServiceMap.get(serviceClass.getName());
		} else {
			Object obj = createService(serviceClass, client);
			mServiceMap.put(serviceClass.getName(), obj);
			return (S) obj;
		}
	}


	private <S> S createService(Class<S> serviceClass) {
		//custom OkHttp
		OkHttpClient.Builder httpClient = new OkHttpClient.Builder();
		//time our
		httpClient.connectTimeout(DEFAULT_TIMEOUT, TimeUnit.SECONDS);
		httpClient.writeTimeout(DEFAULT_TIMEOUT, TimeUnit.SECONDS);
		httpClient.readTimeout(DEFAULT_TIMEOUT, TimeUnit.SECONDS);
		//cache
		File httpCacheDirectory = new File(mContext.getCacheDir(), "OkHttpCache");
		httpClient.cache(new Cache(httpCacheDirectory, 10 * 1024 * 1024));
		//Interceptor
		HttpLoggingInterceptor httpLoggingInterceptor
				= new HttpLoggingInterceptor();
		httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
		httpClient.addInterceptor(httpLoggingInterceptor);
		//httpClient.addInterceptor(new CacheControlInterceptor());

		return createService(serviceClass, httpClient.build());
	}


	private <S> S createService(Class<S> serviceClass, OkHttpClient client) {
		String end_point = "";/// 修改可替换
		try {
			Field field1 = serviceClass.getField("end_point");
			end_point = (String) field1.get(serviceClass);
		} catch (NoSuchFieldException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.getMessage();
			e.printStackTrace();
		}

		Retrofit retrofit = new Retrofit.Builder()
				.baseUrl(end_point)
				.addConverterFactory(GsonConverterFactory.create())
				.client(client)
				.build();

		return retrofit.create(serviceClass);
	}

	private class CacheControlInterceptor implements Interceptor {
		@Override
		public Response intercept(Chain chain) throws IOException {
			Request request = chain.request();
			//if (!AppUtils.isNetworkConnected(mContext)) {
				request = request.newBuilder()
				                 .cacheControl(CacheControl.FORCE_CACHE)
				                 .build();
			//}

			Response response = chain.proceed(request);

			// AppUtils.isNetworkConnected(mContext)
			if (true) {
				int maxAge = 60 * 60; // read from cache for 1 minute
				response.newBuilder()
				        .removeHeader("Pragma")
				        .header("Cache-Control", "public, max-age=" + maxAge)
				        .build();
			} else {
				int maxStale = 60 * 60 * 24 * 28; // tolerate 4-weeks stale
				response.newBuilder()
				        .removeHeader("Pragma")
				        .header("Cache-Control", "public, only-if-cached, max-stale=" + maxStale)
				        .build();
			}
			return response;
		}
	}
}
