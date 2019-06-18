package com.eyow.weather.ui.reading;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

import com.eyow.weather.BR;
import com.eyow.weather.R;
import com.eyow.weather.data.remote.model.Feed;

import java.util.List;


/**
 * Created by lsl on 2016/12/24.
 */
public class FeedsAdapter extends RecyclerView.Adapter<FeedsAdapter.ViewHolder> {

    private List<Feed> feeds;


    public FeedsAdapter(List<Feed> list) {
        feeds = list;
    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ViewDataBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                R.layout.item_feed, parent, false);
        return new ViewHolder(binding);
    }


    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final Feed feed = feeds.get(position);
        ViewDataBinding viewDataBinding = holder.getViewDataBinding();
        viewDataBinding.setVariable(BR.feed, feed);
        viewDataBinding.executePendingBindings();
    }


    @Override
    public int getItemCount() {
        return feeds != null ? feeds.size() : 0;
    }


    public void setData(List<Feed> pictures) {
        this.feeds = pictures;
        notifyDataSetChanged();
    }


    public void addData(List<Feed> data) {
        feeds.addAll(data);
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
