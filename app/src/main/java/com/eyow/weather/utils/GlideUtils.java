package com.eyow.weather.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

/**
 * Created by lsl on 2017/1/10.
 */
public class GlideUtils {

    /**
     * 获取web图片
     *
     * @param context 上下文
     * @param url Image 路径
     * @param defaultDrawableResId 默认加载的图片
     * @param imageView 目标
     */
    public static void displayImage(Context context, String url, int defaultDrawableResId, ImageView imageView) {
        Glide.with(context)
             .load(url)
             .error(defaultDrawableResId)
             .centerCrop()
             .into(imageView);
    }


    /**
     * 获取web图片
     *
     * @param context 上下文
     * @param url Image 路径
     * @param defaultDrawable 默认加载的图片
     * @param imageView 目标
     */
    public static void displayImage(Context context, String url, Drawable defaultDrawable, ImageView imageView) {
        Glide.with(context)
             .load(url)
             .diskCacheStrategy(DiskCacheStrategy.SOURCE)
             .error(defaultDrawable)
             .centerCrop()
             .into(imageView);
    }

    /**
     * 获取web图片 不从公司服务器
     *
     * @param context 上下文
     * @param imageUrl WebImage 路径
     * @param defaultDrawableResId 默认加载的图片
     * @param imageView 目标id
     */
    public static void displayCircleImage(Context context, String imageUrl, int defaultDrawableResId, ImageView imageView) {
        Glide.with(context)
             .load(imageUrl)
             .error(defaultDrawableResId)
             .centerCrop()
             .transform(new GlideCircleTransform(context))
             .into(imageView);
    }
}
