package com.eyow.weather.ui.article;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseFragment;
import com.eyow.weather.data.local.entity.GankEntity;
import com.eyow.weather.databinding.FragmentGankBinding;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;


/**
 * Created by lsl on 2017/1/3.
 */

@Singleton
public class ArticleFragment extends BaseFragment implements ArticleContract.View, SwipeRefreshLayout.OnRefreshListener {

    private static final String ARG_CATEGORY = "arg_category";

    private FragmentGankBinding binding;
    private ArticleContract.Presenter mPresenter;
    private ArticleAdapter mAdapter;
    private boolean mIsFirstTimeTouchBottom = true;
    private boolean isRefresh = false;
    private int mPage = 1;


    public static ArticleFragment newInstance(String category) {
        ArticleFragment fragment = new ArticleFragment();
        Bundle bundle = new Bundle();
        bundle.putString(ARG_CATEGORY, category);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Inject
    public ArticleFragment() { }


    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_gank, container, false);
        binding.srlGank.setOnRefreshListener(this);
        setupRecyclerView();
        return binding.getRoot();
    }


    @Override
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                binding.srlGank.setRefreshing(true);
            }
        }, 100);
        mPresenter.loadData(mPage);
    }


    private void setupRecyclerView() {
        mAdapter = new ArticleAdapter(new ArrayList<GankEntity>(0), mPresenter);
        final LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity());
        binding.rvGank.setLayoutManager(layoutManager);
        binding.rvGank.setHasFixedSize(true);
        binding.rvGank.setAdapter(mAdapter);
        binding.rvGank.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                boolean isBottom = layoutManager.findLastCompletelyVisibleItemPosition() >= mAdapter.getItemCount() - 5;
                if (!binding.srlGank.isRefreshing() && isBottom) {
                    isRefresh = false;
                    if (!mIsFirstTimeTouchBottom) {
                        binding.srlGank.setRefreshing(true);
                        mPage += 1;
                        mPresenter.loadData(mPage);
                    } else {
                        mIsFirstTimeTouchBottom = false;
                    }
                }
            }
        });
    }


    @Override
    public void setPresenter(ArticleContract.Presenter presenter) {
        this.mPresenter = presenter;
    }


    @Override
    public void showGank(List<GankEntity> list) {
        if (mIsFirstTimeTouchBottom || isRefresh) {
            mAdapter.setData(list);
        } else {
            mAdapter.addData(list);
        }

        if (binding.srlGank.isRefreshing()) {
            binding.srlGank.setRefreshing(false);
        }
    }


    @Override
    public void showGankDetailUi(GankEntity gank) {
        Intent intent = ArticleWebActivity.newIntent(getContext(), gank.getUrl(), gank.getDesc());
        startActivity(intent);
    }


    @Override
    public void onRefresh() {
        mPage = 1;
        // 刷新数据，需清除已有数据及缓存
        isRefresh = true;
        mPresenter.loadData(mPage);
    }
}
