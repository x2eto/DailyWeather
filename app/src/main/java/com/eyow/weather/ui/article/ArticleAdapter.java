package com.eyow.weather.ui.article;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.eyow.weather.R;
import com.eyow.weather.BR;
import com.eyow.weather.data.local.entity.GankEntity;

import java.util.List;


/**
 * Created by lsl on 2017/1/3.
 */
public class ArticleAdapter extends RecyclerView.Adapter<ArticleAdapter.ViewHolder> {

    private List<GankEntity> ganks;
    private ArticleContract.Presenter mUserActionsListener;


    public ArticleAdapter(List<GankEntity> ganks, ArticleContract.Presenter userActionsListener) {
        this.ganks = ganks;
        mUserActionsListener = userActionsListener;
    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ViewDataBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()), R.layout.item_gank,
                parent, false);
        return new ViewHolder(binding);
    }


    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final GankEntity gank = ganks.get(position);
        // Create the action handler for the view
        ArticleItemActionHandler itemActionHandler = new ArticleItemActionHandler(mUserActionsListener);
        holder.getBinding().setVariable(BR.actionHandler, itemActionHandler);
        holder.getBinding().setVariable(BR.gank, gank);
        holder.getBinding().executePendingBindings();
    }


    @Override
    public int getItemCount() {
        return ganks != null ? ganks.size() : 0;
    }


    public void setData(List<GankEntity> ganks) {
        this.ganks = ganks;
        notifyDataSetChanged();
    }


    public void addData(List<GankEntity> data) {
        ganks.addAll(data);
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


        public ViewDataBinding getBinding() {
            return binding;
        }
    }
}
