package com.eyow.daily.ui.favorite;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.eyow.daily.BR;
import com.eyow.daily.R;
import com.eyow.daily.data.remote.model.Feed;
import com.eyow.daily.databinding.FeedListFooterBinding;
import com.eyow.daily.databinding.ItemFavoriteBinding;
import com.eyow.daily.widget.RecyclerDelegate;

import java.util.List;

/**
 * Created by lsl on 2016/12/24.
 */
public class FavoriteAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_FOOTER = 30001;
    private static final int TYPE_ITEM = 30002;
    private List<Feed> feeds;
    private String footerTxt = "正在加载中";
    private RecyclerDelegate mDelegate;


    public FavoriteAdapter(List<Feed> list, RecyclerDelegate delegate) {
        feeds = list;
        mDelegate = delegate;
    }


    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == TYPE_ITEM) {
            ItemFavoriteBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                    R.layout.item_favorite, parent, false);
            return new RecyclerViewHolder(binding);
        } else if (viewType == TYPE_FOOTER) {
            FeedListFooterBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                    R.layout.feed_list_footer, parent, false);
            return new FooterViewHolder(binding);
        }
        return null;
    }


    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (getItemViewType(position) == TYPE_ITEM) {
            final Feed feed = feeds.get(position);
            ItemFavoriteBinding binding = ((RecyclerViewHolder) holder).getViewDataBinding();
            binding.setPosition(position);
            binding.setDelegate(mDelegate);
            binding.setVariable(BR.feed, feed);
            binding.executePendingBindings();
        } else if (getItemViewType(position) == TYPE_FOOTER) {
            FeedListFooterBinding binding = ((FooterViewHolder) holder).getViewDataBinding();
            binding.setVariable(BR.footText, getItemCount() > 20 ? footerTxt : "");
            binding.executePendingBindings();
        }
    }


    @Override
    public int getItemViewType(int position) {
        if (position == feeds.size()) {
            return TYPE_FOOTER;
        } else {
            return TYPE_ITEM;
        }
    }


    @Override
    public int getItemCount() {
        return feeds != null ? feeds.size() + 1 : 0;
    }


    //删除数据
    public void removeData(int position) {
        feeds.remove(position);
        notifyItemRemoved(position);
    }


    public void setData(List<Feed> pictures) {
        this.feeds = pictures;
        notifyDataSetChanged();
    }


    public void addData(List<Feed> data) {
        feeds.addAll(data);
        notifyDataSetChanged();
    }


    public void selectItem(int position, boolean selected) {
        Feed feed = feeds.get(position).setSelected(selected);
        notifyItemChanged(position, feed);
    }


    public void setFooterTxt(String footer) {
        this.footerTxt = footer;
    }


    /**
     * 自定义ViewHolder
     */
    static class RecyclerViewHolder extends RecyclerView.ViewHolder {

        private final ItemFavoriteBinding binding;


        public RecyclerViewHolder(ItemFavoriteBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }


        public ItemFavoriteBinding getViewDataBinding() {
            return binding;
        }
    }

    static class FooterViewHolder extends RecyclerView.ViewHolder {

        private final FeedListFooterBinding binding;


        public FooterViewHolder(FeedListFooterBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }


        public FeedListFooterBinding getViewDataBinding() {
            return binding;
        }
    }
}
