package com.eyow.weather.ui.picturedetail;

import android.app.Activity;
import android.content.Intent;
import androidx.databinding.DataBindingUtil;
import android.os.Build;
import android.os.Bundle;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.data.repository.PicturesRepository;
import com.eyow.weather.data.remote.model.UnSplash;
import com.eyow.weather.databinding.ActivityPictureDetailBinding;


/**
 * 图片详情
 *
 * @author adve
 */
public class PictureDetailActivity extends BaseActivity implements PictureContract.View {

    private static final String EXTRA_UNSPLASH = "extra_unsplash";
    public static final String TRANSIT_PIC = "picture";
    private UnSplash unsplash;

    private PictureContract.Presenter mPresenter;
    private ActivityPictureDetailBinding binding;


    public static Intent newIntent(Activity activity, UnSplash unsplash) {
        Intent intent = new Intent(activity, PictureDetailActivity.class);
        intent.putExtra(EXTRA_UNSPLASH, unsplash);
        return intent;
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        unsplash = (UnSplash) getIntent().getSerializableExtra(EXTRA_UNSPLASH);

        binding = DataBindingUtil.setContentView(this, R.layout.activity_picture_detail);
        bindToolbar(binding.toolbar);

        mPresenter  = new PicturePresenter(new PicturesRepository(),this);
        if (unsplash != null) {
            bindUnsplash(unsplash);
            mPresenter.loadPicture(unsplash.id);
        }
    }


    private void bindUnsplash(UnSplash unsplash) {binding.setUnsplash(unsplash);}


    @Override
    public void onBackPressed() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            finishAfterTransition();
        }
        super.onBackPressed();
    }


    @Override
    public boolean canBack() {
        return true;
    }


    @Override
    public void showPicture(UnSplash unsplash) {
        bindUnsplash(unsplash);
    }


    @Override
    public void setPresenter(PictureContract.Presenter presenter) {
        mPresenter = presenter;
    }
}
