package com.eyow.weather.ui.pictures;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.eyow.weather.R;
import com.eyow.weather.BR;
import com.eyow.weather.data.remote.model.UnSplash;

import java.util.List;


/**
 * Created by lsl on 2016/12/24.
 */
public class PicturesAdapter extends RecyclerView.Adapter<PicturesAdapter.ViewHolder> {

    private List<UnSplash> pictures;
    private PicturesContract.Presenter mUserActionsListener;


    public PicturesAdapter(List<UnSplash> list, PicturesContract.Presenter userActionsListener) {
        pictures = list;
        mUserActionsListener = userActionsListener;
    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ViewDataBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                R.layout.item_picture, parent, false);
        return new ViewHolder(binding);
    }


    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final UnSplash unsplash = pictures.get(position);
        ViewDataBinding viewDataBinding = holder.getViewDataBinding();
        viewDataBinding.setVariable(BR.actionsListener, mUserActionsListener);
        viewDataBinding.setVariable(BR.unsplash, unsplash);
        viewDataBinding.executePendingBindings();
    }


    @Override
    public int getItemCount() {
        return pictures != null ? pictures.size() : 0;
    }


    public void setData(List<UnSplash> pictures) {
        this.pictures = pictures;
        notifyDataSetChanged();
    }


    public void addData(List<UnSplash> data) {
        pictures.addAll(data);
        notifyDataSetChanged();
    }


    /**
     * 自定义ViewHolder
     */
    static class ViewHolder extends RecyclerView.ViewHolder {

        private final ViewDataBinding binding;

        public ViewHolder(ViewDataBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }


        public ViewDataBinding getViewDataBinding() {
            return binding;
        }
    }
}
