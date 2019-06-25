package com.eyow.daily.utils;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.databinding.BindingAdapter;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import static com.eyow.daily.utils.TimeUtil.getTimeRange;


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

                .load(url)
                .fitCenter()
                .into(view);
    }





    @BindingAdapter({"circleUrl", "error"})
    public static void displayCircleImage(ImageView view, String url, Drawable error) {
        RequestOptions options = RequestOptions.circleCropTransform();
        Glide.with(view.getContext())
                .load(url)

                .error(error)
                .apply(options)
                .into(view);
    }


    @BindingAdapter("circleImage")
    public static void displayLocalCircleImage(ImageView view, Drawable img) {
        RequestOptions options = RequestOptions.circleCropTransform();
        Glide.with(view.getContext())
                .load(img)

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



}
