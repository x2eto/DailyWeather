package com.eyow.weather.ui.pictures;

import androidx.databinding.DataBindingUtil;

import android.os.Bundle;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.data.repository.PicturesRepository;
import com.eyow.weather.databinding.ActivityPictureBinding;
import com.eyow.weather.utils.ActivityUtils;

import dagger.android.AndroidInjection;


/**
 * 图片
 */
public class PicturesActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidInjection.inject(this);
        ActivityPictureBinding binding = DataBindingUtil.setContentView(this, R.layout.activity_picture);
        bindToolbar(binding.toolbarPicture);

        PicturesFragment fragment = (PicturesFragment) getSupportFragmentManager().findFragmentById(R.id.contentFrame);
        if (fragment == null) {
            // Create the fragment
            fragment = PicturesFragment.newInstance();
            ActivityUtils.addFragmentToActivity(
                    getSupportFragmentManager(), fragment, R.id.contentFrame);
        }
        PicturesPresenter presenter = new PicturesPresenter(new PicturesRepository(), fragment);
        fragment.setPresenter(presenter);
    }


    @Override
    public boolean canBack() {
        return true;
    }
}
