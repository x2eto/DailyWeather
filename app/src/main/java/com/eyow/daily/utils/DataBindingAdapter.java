package com.eyow.daily.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;

import static com.eyow.daily.utils.TimeUtil.getTimeRange;
import static com.eyow.daily.utils.TimeUtil.timeStylized;

/**
 * Created by lsl on 2017/1/12.
 */
public class DataBindingAdapter {

    @BindingAdapter("prettyTime")
    public static void setDate(TextView view, String time) {
        view.setText(time != null ? getTimeRange(time) : null);
    }


    @BindingAdapter("stylizeTime")
    public static void stylized(TextView view, String time) {
        view.setText(time != null ? timeStylized(time) : null);
    }


    /**
     * 根据url load网络图片
     *
     * @param view 添加图片的ImageView
     * @param url 网络图片路径
     */
    @BindingAdapter("imageUrl")
    public static void loadImage(ImageView view, String url) {
        Glide.with(view.getContext())
             .asBitmap()
             .load(url)
             .fitCenter()
             .into(view);
    }


    @BindingAdapter("circleUrl")
    public static void displayCircleImage(ImageView view, String url) {
        RequestOptions options = RequestOptions.circleCropTransform();
        Glide.with(view.getContext())
             .load(url)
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


    @BindingAdapter("indexUpperText")
    public static void indexUpperText(TextView view, String txt) {
        if (txt != null) {
            String word = txt.trim().substring(0, 1).toUpperCase();
            view.setText(word);
        }
    }


    @BindingAdapter({ "android:layout_height" })
    public static void setLayoutParams(ImageView view, int height) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = height;
        view.setLayoutParams(layoutParams);
    }


    @BindingAdapter("roundUrl")
    public static void roundImage(ImageView view, String url) {
        Context context = view.getContext();
        RequestOptions options = new RequestOptions().transform(new GlideRoundTransform(context, 4));
        Glide.with(context)
             .asBitmap()
             .override(getW(context))
             .load(url)
             .apply(options)
             .into(view);
    }


    public static int getW(Context context) {
        DisplayMetrics dm = context.getResources().getDisplayMetrics();
        return dm.widthPixels;
    }
}
