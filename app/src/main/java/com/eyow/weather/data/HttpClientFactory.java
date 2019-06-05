package com.eyow.weather.data;

import java.io.InputStream;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/**
 * Created by lsl on 2016/11/25.
 */

public class HttpClientFactory {
    private static final int DEFAULT_TIMEOUT = 30;

    private static SSLSocketFactory sslSocketFactory;
    private static HttpClientFactory mInstance;
    private static OkHttpClient.Builder builder;

    private HostnameVerifier mHostnameVerifier = new HostnameVerifier() {
        @Override
        public boolean verify(String hostname, SSLSession session) {
            return true;
        }
    };


    /**
     *
     * @return
     */
    public static HttpClientFactory getInstance() {
        if (mInstance == null) {
            synchronized (HttpClientFactory.class) {
                if (mInstance == null) {
                    mInstance = new HttpClientFactory();
                }
            }
        }
        return mInstance;
    }


    /**
     *
     */
    private HttpClientFactory() {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        builder = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .hostnameVerifier(mHostnameVerifier)
                .connectTimeout(DEFAULT_TIMEOUT, TimeUnit.SECONDS)
                .writeTimeout(DEFAULT_TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(DEFAULT_TIMEOUT, TimeUnit.SECONDS);
        //if (BuildConfig.DEBUG) {
        //    builder.addNetworkInterceptor(new StethoInterceptor());
        //}
    }


    /**
     *
     * @return
     */
    public OkHttpClient getClient() {
        if (sslSocketFactory != null) {
            builder.sslSocketFactory(sslSocketFactory, new HTTPSTrustManager());
        } else {
            builder.sslSocketFactory(HTTPSTrustManager.allowAllSSLSocketFactory(), new HTTPSTrustManager());
        }

        return builder.build();
    }


    /**
     * 设置https证书
     */
    public void setCertificates(InputStream inputStream) {
        if (inputStream != null) {
            this.sslSocketFactory = HTTPSTrustManager.buildSSLSocketFactory(inputStream);
        }
    }
}
