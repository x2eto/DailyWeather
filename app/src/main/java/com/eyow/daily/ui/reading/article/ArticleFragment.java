package com.eyow.daily.ui.reading.article;


import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseFragment;
import com.eyow.daily.data.remote.model.Article;
import com.eyow.daily.data.repository.ReadingRepository;
import com.eyow.daily.databinding.FragmentArticleBinding;
import com.eyow.daily.widget.RecyclerDelegate;
import com.eyow.daily.widget.EndlessOnScrollListener;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.android.support.AndroidSupportInjection;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;


public class ArticleFragment extends BaseFragment implements RecyclerDelegate<Article> {

    private static final String TAG = "ArticleFragment";

    private static final String ARG_CATEGORY = "arg_category";
    private static final int INITIAL_PAGE = 1;

    @Inject
    ReadingRepository repository;

    private int currentPage = 1;
    private String category;
    private ArticleAdapter adapter;
    private FragmentArticleBinding binding;


    public static ArticleFragment newInstance(String category) {
        ArticleFragment fragment = new ArticleFragment();
        Bundle bundle = new Bundle();
        bundle.putString(ARG_CATEGORY, category);
        fragment.setArguments(bundle);
        return fragment;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AndroidSupportInjection.inject(this);
        category = getArguments().getString(ARG_CATEGORY);
    }

    private void fetchData(int pageNumber, boolean isLoadMore) {
        currentPage = pageNumber;
        repository.loadArticles(category, pageNumber)
                .subscribe(new Observer<List<Article>>() {
                    @Override
                    public void onSubscribe(Disposable d) {

                    }

                    @Override
                    public void onNext(List<Article> articles) {
                        if (isLoadMore) {
                            adapter.addData(articles);
                        } else {
                            adapter.setData(articles);
                        }
                    }

                    @Override
                    public void onError(Throwable e) {

                    }

                    @Override
                    public void onComplete() {
                        if (binding.srlArticle.isRefreshing()) {
                            binding.srlArticle.setRefreshing(false);
                        }
                    }
                });
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_article, container, false);
        adapter = new ArticleAdapter(new ArrayList<>(), this);
        EndlessOnScrollListener listener = new EndlessOnScrollListener(this);
        binding.rvArticle.setAdapter(adapter);
        binding.rvArticle.setHasFixedSize(true);
        binding.rvArticle.addOnScrollListener(listener);
        binding.srlArticle.setOnRefreshListener(() -> {
            fetchData(INITIAL_PAGE, false);
        });
        return binding.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        fetchData(INITIAL_PAGE, false);
    }


    @Override
    public void onItemClick(int position, Article item) {
        Intent intent = ArticleWebActivity.newIntent(getContext(), item, false);
        startActivity(intent);
    }

    @Override
    public boolean onItemLongClick(int position, Article item) {
        return false;
    }

    @Override
    public void onLoadMore() {
        fetchData(currentPage + 1, true);
    }
}
