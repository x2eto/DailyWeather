package com.eyow.daily.ui.picture;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.eyow.daily.BR;
import com.eyow.daily.R;
import com.eyow.daily.data.remote.model.Picture;
import com.eyow.daily.databinding.FeedListFooterBinding;
import com.eyow.daily.databinding.ItemPictureBinding;
import com.eyow.daily.widget.RecyclerDelegate;
import java.util.List;

/**
 * Created by lsl on 2016/12/24.
 */
public class PictureAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_FOOTER = 30001;
    private static final int TYPE_ITEM = 30002;
    private List<Picture> pictures;
    private String footerTxt = "正在加载中";
    private RecyclerDelegate mDelegate;


    public PictureAdapter(List<Picture> list, RecyclerDelegate delegate) {
        pictures = list;
        mDelegate = delegate;
    }


    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == TYPE_ITEM) {
            ItemPictureBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                    R.layout.item_picture, parent, false);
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
            final Picture picture = pictures.get(position);
            ItemPictureBinding binding = ((RecyclerViewHolder) holder).getViewDataBinding();
            binding.setDelegate(mDelegate);
            binding.setVariable(BR.picture, picture);
            binding.executePendingBindings();
        } else if (getItemViewType(position) == TYPE_FOOTER) {
            FeedListFooterBinding binding = ((FooterViewHolder) holder).getViewDataBinding();
            binding.setVariable(BR.footText, getItemCount() > 15 ? footerTxt : "");
            binding.executePendingBindings();
        }
    }


    @Override
    public int getItemViewType(int position) {
        if (position == pictures.size()) {
            return TYPE_FOOTER;
        } else {
            return TYPE_ITEM;
        }
    }


    @Override
    public int getItemCount() {
        return pictures != null ? pictures.size() + 1 : 0;
    }


    public void setData(List<Picture> pictures) {
        this.pictures = pictures;
        notifyDataSetChanged();
    }


    public void addData(List<Picture> data) {
        pictures.addAll(data);
        notifyDataSetChanged();
    }


    public void setFooterTxt(String footer) {
        this.footerTxt = footer;
    }


    /**
     * 自定义ViewHolder
     */
    static class RecyclerViewHolder extends RecyclerView.ViewHolder {

        private final ItemPictureBinding binding;


        public RecyclerViewHolder(ItemPictureBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }


        public ItemPictureBinding getViewDataBinding() {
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
