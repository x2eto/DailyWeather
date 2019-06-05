package com.eyow.weather.utils;

import android.content.Context;
import android.databinding.BindingAdapter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.bumptech.glide.DrawableRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.eyow.funnyday.data.entity.UnSplash;

/**
 * Created by lsl on 2017/1/12.
 */
public class DataBindingAdapter {

    /**
     * 根据url load网络图片
     *
     * @param view 添加图片的ImageView
     * @param url 网络图片路径
     * @param error 加载错误时显示的图片
     */
    @BindingAdapter({ "bind:imageUrl", "bind:error" })
    public static void  loadImage(ImageView view, String url, Drawable error) {
        if (!TextUtils.isEmpty(url)) {
            GlideUtils.displayImage(view.getContext(), url, error, view);
        }
    }


    @BindingAdapter({ "bind:unsplash", "bind:error" })
    public static void unsplashImage(ImageView view, UnSplash unsplash, Drawable error) {
        if (unsplash == null || unsplash.urls == null) {
            return;
        }
        if (!TextUtils.isEmpty(unsplash.urls.regular)) {
            DrawableRequestBuilder<String> thumbnailRequest = Glide.with(view.getContext())
                                                                   .load(unsplash.urls.thumb);
            Glide.with(view.getContext())
                 .load(unsplash.urls.regular)
                 .diskCacheStrategy(DiskCacheStrategy.SOURCE)
                 .override(getW(view.getContext()), getH(view.getContext(),unsplash))
                 .priority(Priority.HIGH)
                 .thumbnail(thumbnailRequest)
                 .error(error)
                 .into(view);
        }
    }


    @BindingAdapter({ "bind:circleUrl", "bind:error" })
    public static void displayCircleImage(ImageView view, String url, Drawable error) {
        if (!TextUtils.isEmpty(url)) {
            Glide.with(view.getContext())
                 .load(url)
                 .error(error)
                 .centerCrop()
                 .transform(new GlideCircleTransform(view.getContext()))
                 .into(view);
        }
    }


    @BindingAdapter({ "android:layout_height" })
    public static void setLayoutParams(ImageView view, int height) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = height;
        view.setLayoutParams(layoutParams);
    }


    public static int getW(Context context) {
        DisplayMetrics dm = context.getResources().getDisplayMetrics();
        return dm.widthPixels;
    }


    public static int getH(Context context, UnSplash unsplash) {
        DisplayMetrics dm = context.getResources().getDisplayMetrics();
        return (int) 1.0 * unsplash.height * dm.widthPixels / unsplash.width;
    }
}
