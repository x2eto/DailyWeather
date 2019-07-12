package com.eyow.daily.ui.picture;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseActivity;
import com.eyow.daily.data.remote.model.Picture;
import com.eyow.daily.data.repository.PictureRepository;
import com.eyow.daily.databinding.ActivityPictureBinding;
import com.eyow.daily.utils.ActivityUtils;
import com.eyow.daily.widget.RecyclerDelegate;
import com.google.gson.Gson;

import dagger.android.AndroidInjection;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.support.HasSupportFragmentInjector;

import java.util.ArrayList;

import javax.inject.Inject;

public class PictureActivity extends BaseActivity implements HasSupportFragmentInjector {
    private static final String TAG = "PictureActivity";

    private ActivityPictureBinding binding;

    @Inject
    DispatchingAndroidInjector<Fragment> dispatchingAndroidInjector;

    public static void start(Context context) {
        Intent intent = new Intent(context, PictureActivity.class);
        context.startActivity(intent);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidInjection.inject(this);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_picture);
        initToolbar();
        PictureFragment fragment = (PictureFragment) getSupportFragmentManager().findFragmentById(R.id.contentFrame);
        if (fragment == null) {
            fragment = PictureFragment.newInstance();
            ActivityUtils.addFragmentToActivity(
                    getSupportFragmentManager(), fragment, R.id.contentFrame);
        }
    }


    private void initToolbar() {
        Toolbar toolbar = binding.toolbarPicture;
        toolbar.setTitle("");
        bindToolbar(toolbar);
    }


    @Override
    public boolean canBack() {
        return true;
    }

    @Override
    public AndroidInjector<Fragment> supportFragmentInjector() {
        return dispatchingAndroidInjector;
    }
}
