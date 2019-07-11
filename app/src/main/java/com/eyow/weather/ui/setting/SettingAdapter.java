package com.eyow.weather.ui.setting;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;

import com.eyow.weather.BR;
import com.eyow.weather.R;
import com.eyow.weather.databinding.ItemSettingBinding;

import java.util.List;


/**
 * Created by lsl on 2019/07/11.
 */
public class SettingAdapter extends RecyclerView.Adapter<SettingAdapter.ViewHolder> {

    private List<SetBean> settings;
    private Action actionHelper;


    public SettingAdapter(List<SetBean> list, Action helper) {
        this.settings = list;
        this.actionHelper = helper;
    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ItemSettingBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                R.layout.item_setting, parent, false);
        return new ViewHolder(binding);
    }


    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        final SetBean setBean = settings.get(position);
        ItemSettingBinding dataBinding = holder.getViewDataBinding();
        dataBinding.setVariable(BR.data, setBean);
        dataBinding.clSetting.setOnClickListener(v -> actionHelper.onItemClick(setBean));
        dataBinding.itemRightIcon.setOnClickListener(v -> actionHelper.onRightClick(setBean));
        dataBinding.executePendingBindings();
    }


    @Override
    public int getItemCount() {
        return settings != null ? settings.size() : 0;
    }


    public void setData(List<SetBean> pictures) {
        this.settings = pictures;
        notifyDataSetChanged();
    }


    public void addData(List<SetBean> data) {
        settings.addAll(data);
        notifyDataSetChanged();
    }


    /**
     * 自定义ViewHolder
     */
    static class ViewHolder extends RecyclerView.ViewHolder {

        private final ItemSettingBinding binding;

        public ViewHolder(ItemSettingBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }


        public ItemSettingBinding getViewDataBinding() {
            return binding;
        }
    }

    public interface Action {
        void onItemClick(SetBean item);

        void onRightClick(SetBean item);
    }
}
