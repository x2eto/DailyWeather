package com.eyow.daily.ui.picture;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import com.eyow.daily.R;
import com.eyow.daily.base.BaseActivity;
import com.eyow.daily.data.remote.model.Picture;
import com.eyow.daily.data.repository.PictureRepository;
import com.eyow.daily.databinding.ActivityPictureBinding;
import com.eyow.daily.widget.RecyclerDelegate;
import com.google.gson.Gson;
import dagger.android.AndroidInjection;
import java.util.ArrayList;
import javax.inject.Inject;

public class PictureActivity extends BaseActivity implements RecyclerDelegate<Picture> {
    private static final String TAG = "PictureActivity";
    private static final int INITIAL_PAGE = 1;

    @Inject
    PictureRepository repository;
    @Inject
    Gson gson;

    private ActivityPictureBinding binding;
    private PictureAdapter adapter;
    private int currentPage = 1;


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
        initView();
        fetchData(INITIAL_PAGE, false);
    }


    private void initToolbar() {
        Toolbar toolbar = binding.toolbarPicture;
        toolbar.setTitle("");
        bindToolbar(toolbar);
    }


    private void initView() {
        adapter = new PictureAdapter(new ArrayList<>(), this);
        binding.rvPicture.setAdapter(adapter);
        binding.rvPicture.setHasFixedSize(true);
        binding.srlPicture.setOnRefreshListener(() -> {
            fetchData(INITIAL_PAGE, false);
        });
    }


    private void fetchData(int pageNumber, boolean isLoadMore) {
        currentPage = pageNumber;
        repository.loadPictures(pageNumber)
                  .subscribe(pictures -> {
                      Log.d(TAG, "onNext: " + gson.toJson(pictures));
                      if (isLoadMore) {
                          adapter.addData(pictures);
                      } else {
                          adapter.setData(pictures);
                      }
                  }, throwable -> {
                      if (binding.srlPicture.isRefreshing()) {
                          binding.srlPicture.setRefreshing(false);
                      }
                  }, () -> {
                      if (binding.srlPicture.isRefreshing()) {
                          binding.srlPicture.setRefreshing(false);
                      }
                  });
    }


    @Override
    public void onItemClick(int position, Picture item) {

    }


    @Override
    public boolean onItemLongClick(int position, Picture item) {
        return false;
    }


    @Override
    public void onLoadMore() {
        if (!binding.srlPicture.isRefreshing()) {
            fetchData(currentPage + 1, true);
        }
    }


    @Override public boolean canBack() {
        return true;
    }
}
