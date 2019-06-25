package com.eyow.daily.ui.favorite;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.eyow.daily.BR;
import com.eyow.daily.R;
import com.eyow.daily.data.remote.model.Feed;
import com.eyow.daily.databinding.FeedListFooterBinding;
import com.eyow.daily.databinding.ItemFavoriteBinding;

import java.util.List;

/**
 * Created by lsl on 2016/12/24.
 */
public class FavoriteAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements OnSlidingListener {

    private static final int TYPE_FOOTER = 30001;
    private static final int TYPE_ITEM = 30002;
    private List<Feed> feeds;
    private OnSlidingClickListener listener;
    private String footerTxt = "正在加载中";
    private RecyclerItemView recyclers;
    private Context context;


    public FavoriteAdapter(List<Feed> list) {
        feeds = list;
    }


    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        context = parent.getContext();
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
            binding.layoutLeft.getLayoutParams().width = getScreenWidth(context);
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
        if (position + 1 == getItemCount()) {
            return TYPE_FOOTER;
        } else {
            return TYPE_ITEM;
        }
    }


    @Override
    public int getItemCount() {
        return feeds != null ? feeds.size() : 0;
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


    public void setFooterTxt(String footer) {
        this.footerTxt = footer;
    }

    @Override
    public void onMenuIsOpen(View view) {
        recyclers = (RecyclerItemView) view;
    }

    @Override
    public void onDownOrMove(RecyclerItemView recycler) {
        if (menuIsOpen()) {
            if (recyclers != recycler) {
                closeMenu();
            }
        }
    }

    //关闭菜单
    public void closeMenu() {
        recyclers.closeMenu();
        recyclers = null;

    }

    // 判断是否有菜单打开
    public Boolean menuIsOpen() {
        if (recyclers != null) {
            return true;
        }
        return false;
    }

    //设置在滑动侦听器上
    public void setOnSlidListener(OnSlidingClickListener listener) {
        this.listener = listener;
    }

    // 在滑动视图上单击侦听器
    public interface OnSlidingClickListener {
        void onItemClick(View view, int position);

        void onDeleteCilck(View view, int position);
    }

    /**
     * 自定义ViewHolder
     */
    static class RecyclerViewHolder extends RecyclerView.ViewHolder {

        private final ItemFavoriteBinding binding;

        public RecyclerViewHolder(ItemFavoriteBinding binding) {
            super(binding.getRoot());
//            ((RecyclerItemView) binding.getRoot()).setSlidingButtonListener(FavoriteAdapter.this);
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

    public int getScreenWidth(Context context) {
        //窗口管理器
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        //显示度量
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels; //返回屏幕宽度像素
    }
}
