package com.eyow.weather.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.databinding.BindingAdapter;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.eyow.weather.R;
import com.eyow.weather.data.remote.model.UnSplash;

import static com.eyow.weather.utils.TimeUtil.getTimeRange;


/**
 * Created by lsl on 2017/1/12.
 */
public class DataBindingAdapter {

    @BindingAdapter("prettyTime")
    public static void setDate(TextView view, String time) {
        view.setText(time != null ? getTimeRange(time) : null);
    }

    /**
     * 根据url load网络图片
     *
     * @param view  添加图片的ImageView
     * @param url   网络图片路径
     * @param error 加载错误时显示的图片
     */
    @BindingAdapter({"imageUrl", "error"})
    public static void loadImage(ImageView view, String url, Drawable error) {
        Glide.with(view.getContext())
                .asBitmap()
                .placeholder(R.drawable.img_void)
                .load(url)
                .fitCenter()
                .into(view);
    }


    @BindingAdapter({"unsplash", "error"})
    public static void unsplashImage(ImageView view, UnSplash unsplash, Drawable error) {
        if (unsplash == null || unsplash.urls == null) {
            return;
        }
        if (!TextUtils.isEmpty(unsplash.urls.regular)) {
            Glide.with(view.getContext())
                    .load(unsplash.urls.regular)
                    .override(getW(view.getContext()), getH(view.getContext(), unsplash))
                    .error(error)
                    .into(view);
        }
    }


    @BindingAdapter({"circleUrl", "error"})
    public static void displayCircleImage(ImageView view, String url, Drawable error) {
        RequestOptions options = RequestOptions.circleCropTransform();
        Glide.with(view.getContext())
                .load(url)
                .placeholder(R.drawable.ic_img_placeholder)
                .error(error)
                .apply(options)
                .into(view);
    }


    @BindingAdapter("circleImage")
    public static void displayLocalCircleImage(ImageView view, Drawable img) {
        RequestOptions options = RequestOptions.circleCropTransform();
        Glide.with(view.getContext())
                .load(img)
                .placeholder(R.drawable.ic_img_placeholder)
                .apply(options)
                .fitCenter()
                .into(view);
    }


    @BindingAdapter({"android:layout_height"})
    public static void setLayoutParams(ImageView view, int height) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = height;
        view.setLayoutParams(layoutParams);
    }

    @BindingAdapter("android:src")
    public static void setSrc(ImageView view, int resId) {
        view.setImageResource(resId);
    }

    @BindingAdapter("android:src")
    public static void setSrc(ImageView view, Bitmap bitmap) {
        view.setImageBitmap(bitmap);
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
