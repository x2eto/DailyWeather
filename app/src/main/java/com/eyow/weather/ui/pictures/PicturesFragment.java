package com.eyow.weather.ui.pictures;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseFragment;
import com.eyow.weather.data.remote.model.UnSplash;
import com.eyow.weather.databinding.FragmentPictureBinding;
import com.eyow.weather.ui.picturedetail.PictureDetailActivity;
import com.eyow.weather.widget.EndlessOnScrollListener;
import com.eyow.weather.widget.RecyclerDelegate;

import java.util.ArrayList;
import java.util.List;


public class PicturesFragment extends BaseFragment implements PicturesContract.View, RecyclerDelegate {
    private static final String TAG = "PicturesFragment";

    private PicturesContract.Presenter mPresenter;
    private FragmentPictureBinding binding;
    private PicturesAdapter mAdapter;
    private boolean mIsFirstTimeTouchBottom = true;
    private int mPage = 1;
    private int prePageSize = 5;
    private int pageSize = 10;


    public PicturesFragment() { }


    public static PicturesFragment newInstance() {return new PicturesFragment();}


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_picture, container, false);
        binding.srlPicture.setOnRefreshListener(() -> {
            mPage = 1;
            mPresenter.loadPictures(mPage, prePageSize);
        });

        setupRecyclerView();
        return binding.getRoot();
    }


    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        new Handler().postDelayed(() -> binding.srlPicture.setRefreshing(true), 358);
        mPresenter.loadPictures(mPage, prePageSize);
    }


    private void setupRecyclerView() {
        mAdapter = new PicturesAdapter(new ArrayList<>(), mPresenter);
        EndlessOnScrollListener listener = new EndlessOnScrollListener(this);
        binding.rvPicture.setHasFixedSize(true);
        binding.rvPicture.setAdapter(mAdapter);
        binding.rvPicture.addOnScrollListener(listener);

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
    public void onItemClick(int position, Object item) {

    }

    @Override
    public boolean onItemLongClick(int position, Object item) {
        return false;
    }

    @Override
    public void onLoadMore() {
        if (!binding.srlPicture.isRefreshing()) {
            if (!mIsFirstTimeTouchBottom) {
                binding.srlPicture.setRefreshing(true);
                mPage += 1;
                mPresenter.loadPictures(mPage, pageSize);
            } else {
                mIsFirstTimeTouchBottom = false;
            }
        }
    }
}
