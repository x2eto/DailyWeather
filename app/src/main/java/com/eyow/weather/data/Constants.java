package com.eyow.weather.data;

/**
 * Created by lsl on 2016/11/23.
 */

public interface Constants {
    int PAGE_SIZE = 10;
    int GANK_SIZE = 10;
    String CACHE_CITY = "cache_city";
    String DEFAULT_CITY = "hangzhou";

    String GANK_BASE_URL = "http://gank.io/api/";

    String HEWEATHER_URL = "https://free-api.heweather.com/";
    String HEWEATHER_KEY = "3a78973fd51a452ab3b3b6bc39f6d0c3";
    String BASE_URL = "http://apis.test.com/";

    String UNSPLASH_CLIENT_ID = "8d8e051773a2069ac93aa7e467cf3ef1d7a59e8597702298e6ac84ea1304400f";
    String UNSPLASH_API_URL = "https://api.unsplash.com/photos/random?client_id=";
    String UNSPLASH_BASE_URL = "https://api.unsplash.com/";

    String TEST_IMG
            = "https://images.unsplash.com/photo-1418338249065-dfea5ee97c3e?ixlib=rb-0.3" +
            ".5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&s=8025b70fac174d85b8d1d64b5f34cd02";
}
