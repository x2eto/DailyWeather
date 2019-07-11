package com.eyow.daily.ui.picture;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseActivity;
import com.eyow.daily.data.remote.model.Article;
import com.eyow.daily.data.remote.model.Picture;
import com.eyow.daily.data.repository.PictureRepository;
import com.eyow.daily.databinding.ActivityPictureBinding;
import com.eyow.daily.ui.favorite.FavoriteAdapter;
import com.eyow.daily.widget.RecyclerDelegate;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public class PictureActivity extends BaseActivity implements RecyclerDelegate<Picture> {

    private static final int INITIAL_PAGE = 1;
    private static final String CATEGORY = "福利";
    @Inject
    PictureRepository repository;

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
        repository.loadArticles(CATEGORY, pageNumber)
                .subscribe(new Observer<List<Article>>() {
                    @Override
                    public void onSubscribe(Disposable d) {

                    }

                    @Override
                    public void onNext(List<Article> articles) {
//                        if (isLoadMore) {
//                            adapter.addData(articles);
//                        } else {
//                            adapter.setData(articles);
//                        }
                    }

                    @Override
                    public void onError(Throwable e) {

                    }

                    @Override
                    public void onComplete() {
                        if (binding.srlPicture.isRefreshing()) {
                            binding.srlPicture.setRefreshing(false);
                        }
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

    }
}
