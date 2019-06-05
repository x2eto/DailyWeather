package com.eyow.weather.modules.pictures;

import android.content.Intent;
import android.databinding.DataBindingUtil;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.ActivityOptionsCompat;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.eyow.weather.R;
import com.eyow.weather.base.BaseFragment;
import com.eyow.weather.data.entity.UnSplash;
import com.eyow.weather.databinding.FragmentPictureBinding;
import com.eyow.weather.modules.picturedetail.PictureDetailActivity;

import java.util.ArrayList;
import java.util.List;

/**
 * Use the {@link PicturesFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class PicturesFragment extends BaseFragment implements PicturesContract.View, SwipeRefreshLayout.OnRefreshListener {
    private static final String TAG = "PicturesFragment";
    private PicturesContract.Presenter mPresenter;
    private FragmentPictureBinding binding;
    private PicturesAdapter mAdapter;
    private boolean mIsFirstTimeTouchBottom = true;
    private int mPage = 1;


    public PicturesFragment() {
        // Required empty public constructor
    }


    /**
     * @return A new instance of fragment PicturesFragment.
     */
    public static PicturesFragment newInstance() {return new PicturesFragment();}


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_picture, container, false);
        binding.srlPicture.setOnRefreshListener(this);

        setupRecyclerView();
        return binding.getRoot();
    }


    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                binding.srlPicture.setRefreshing(true);
            }
        }, 358);
        mPresenter.loadPictures(mPage);
    }


    private void setupRecyclerView() {
        mAdapter = new PicturesAdapter(new ArrayList<UnSplash>(0), mPresenter);
        final LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity());
        binding.rvPicture.setLayoutManager(layoutManager);
        binding.rvPicture.setHasFixedSize(true);
        binding.rvPicture.setAdapter(mAdapter);
        binding.rvPicture.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Log.d(TAG, "onScrolled: LastCompletely" + layoutManager.findLastCompletelyVisibleItemPosition());
                Log.d(TAG, "onScrolled: ItemCount" + mAdapter.getItemCount());
                boolean isBottom = layoutManager.findLastCompletelyVisibleItemPosition() >= mAdapter.getItemCount() - 5;
                if (!binding.srlPicture.isRefreshing() && isBottom) {
                    if (!mIsFirstTimeTouchBottom) {
                        binding.srlPicture.setRefreshing(true);
                        mPage += 1;
                        mPresenter.loadPictures(mPage);
                    } else {
                        mIsFirstTimeTouchBottom = false;
                    }
                }
            }
        });
    }


    @Override
    public void showPictures(Object obj) {
        if (mIsFirstTimeTouchBottom) {
            mAdapter.setData((List<UnSplash>) obj);
        } else {
            mAdapter.addData((List<UnSplash>) obj);
        }

        if (binding.srlPicture.isRefreshing()) {
            binding.srlPicture.setRefreshing(false);
        }
    }


    @Override
    public void showPictureDetailUi(View view, UnSplash unsplash) {
        Intent intent = PictureDetailActivity.newIntent(getActivity(), unsplash);
        ActivityOptionsCompat compat = ActivityOptionsCompat.makeSceneTransitionAnimation(getActivity(), view,
                PictureDetailActivity.TRANSIT_PIC);
        ActivityCompat.startActivity(getActivity(), intent, compat.toBundle());
    }


    @Override
    public void setPresenter(PicturesContract.Presenter presenter) {
        mPresenter = presenter;
    }


    @Override
    public void onRefresh() {
        mPage = 1;
        mPresenter.loadPictures(mPage);
    }
}
