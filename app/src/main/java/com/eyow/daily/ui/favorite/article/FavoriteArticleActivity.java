package com.eyow.daily.ui.favorite.article;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseActivity;
import com.eyow.daily.data.remote.model.Article;
import com.eyow.daily.data.remote.model.Article;
import com.eyow.daily.data.repository.ReadingRepository;
import com.eyow.daily.databinding.ActivityFavoriteBinding;
import com.eyow.daily.ui.reading.FeedWebActivity;
import com.eyow.daily.ui.reading.article.ArticleWebActivity;
import com.eyow.daily.widget.RecyclerDelegate;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.android.AndroidInjection;

public class FavoriteArticleActivity extends BaseActivity implements RecyclerDelegate<Article> {
    private static final String TAG = "FavoriteArticleActivity";

    @Inject
    ReadingRepository repository;
    @Inject
    Gson gson;

    private FavoriteArticleAdapter adapter;
    private ActivityFavoriteBinding binding;
    private boolean isLongClick;
    private List<Article> originalList;
    private List<Article> selectedList = new ArrayList<>();


    public static void start(Context context) {
        Intent intent = new Intent(context, FavoriteArticleActivity.class);
        context.startActivity(intent);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidInjection.inject(this);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_favorite);
        initToolbar();
        initView();
        initData();
    }


    private void initToolbar() {
        Toolbar toolbar = binding.toolbarFavorite;
        toolbar.setTitle("");
        bindToolbar(toolbar);
    }


    private void initView() {
        adapter = new FavoriteArticleAdapter(new ArrayList<>(), this);
        binding.rvFavorite.setAdapter(adapter);
        binding.rvFavorite.setHasFixedSize(true);
        binding.srlFavorite.setOnRefreshListener(() -> {
            if (binding.srlFavorite.isRefreshing()) {
                binding.srlFavorite.setRefreshing(false);
            }
        });
    }


    private void initData() {
        repository.loadAllArticle()
                .subscribe(articles -> {
                    Log.d(TAG, "accept: ");
                    originalList = gson.fromJson(gson.toJson(articles), new TypeToken<List<Article>>() {}.getType());
                    adapter.setData(articles);
                }, throwable -> Log.d(TAG, "accept: " + throwable.getMessage()));
    }


    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R.id.app_bar_delete).setVisible(isLongClick);
        return super.onPrepareOptionsMenu(menu);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.menu_favorite, menu);
        return true;
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.app_bar_delete:
                onDelete();
                return true;
            case android.R.id.home:
                if (isLongClick) {
                    restoreData();
                } else {
                    onBackPressed();
                }
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    private void restoreData() {
        showDeleteMenu(false);
        selectedList.clear();
        adapter.setData(originalList);
    }

    private void onDelete() {
        repository.deleteArticles(selectedList).subscribe(integer -> {
            if (integer > 0) {
                selectedList.clear();
                showDeleteMenu(false);
            }
        }, throwable -> toast("操作失败，请重试！"));
    }


    @Override
    public void onItemClick(int position, Article article) {
        if (isLongClick) {
            if (selectedList.contains(article)) {
                selectedList.remove(article);
                adapter.selectItem(position, false);
            } else {
                selectedList.add(article);
                adapter.selectItem(position, true);
            }
        } else {
            Intent intent = ArticleWebActivity.newIntent(this, article, true);
            startActivity(intent);
        }
    }


    @Override
    public boolean onItemLongClick(int position, Article article) {
        showDeleteMenu(true);
        selectedList.add(article);
        adapter.selectItem(position, true);
        return true;
    }

    @Override
    public void onLoadMore() { }


    private void showDeleteMenu(boolean b) {
        isLongClick = b;
        invalidateOptionsMenu();
    }


    @Override
    public boolean canBack() {
        return true;
    }

    private void toast(String txt) {
        Toast.makeText(FavoriteArticleActivity.this, txt, Toast.LENGTH_SHORT).show();
    }
}
