package com.eyow.daily.ui.reading.article;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

import com.eyow.daily.BR;
import com.eyow.daily.R;
import com.eyow.daily.data.remote.model.Article;
import com.eyow.daily.databinding.FeedListFooterBinding;
import com.eyow.daily.widget.RecyclerDelegate;

import java.util.List;

/**
 * Created by lsl on 2016/12/24.
 */
public class ArticleAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_FOOTER = 30001;
    private static final int TYPE_ITEM = 30002;
    private List<Article> articles;
    private RecyclerDelegate mDelegate;
    private String footerTxt = "正在加载中";


    public ArticleAdapter(List<Article> list, RecyclerDelegate delegate) {
        articles = list;
        mDelegate = delegate;
    }


    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (viewType == TYPE_ITEM) {
            ViewDataBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                    R.layout.item_article, parent, false);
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
            final Article article = articles.get(position);
            ViewDataBinding binding = ((RecyclerViewHolder) holder).getViewDataBinding();
            binding.setVariable(BR.article, article);
            binding.setVariable(BR.delegate, mDelegate);
            binding.executePendingBindings();
        } else if (getItemViewType(position) == TYPE_FOOTER) {
            FeedListFooterBinding binding = ((FooterViewHolder) holder).getViewDataBinding();
            binding.setVariable(BR.footText, getItemCount() > 20 ? footerTxt : "");
            binding.executePendingBindings();
        }
    }


    @Override
    public int getItemViewType(int position) {
        if (position == articles.size()) {
            return TYPE_FOOTER;
        } else {
            return TYPE_ITEM;
        }
    }


    @Override
    public int getItemCount() {
        return articles != null ? articles.size() + 1 : 0;
    }


    public void setData(List<Article> pictures) {
        this.articles = pictures;
        notifyDataSetChanged();
    }


    public void addData(List<Article> data) {
        articles.addAll(data);
        notifyDataSetChanged();
    }


    public void setFooterTxt(String footer) {
        this.footerTxt = footer;
    }


    /**
     * 自定义ViewHolder
     */
    static class RecyclerViewHolder extends RecyclerView.ViewHolder {

        private final ViewDataBinding binding;


        public RecyclerViewHolder(ViewDataBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }


        public ViewDataBinding getViewDataBinding() {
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
