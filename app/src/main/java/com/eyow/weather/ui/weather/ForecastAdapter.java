package com.eyow.weather.ui.weather;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.eyow.weather.BR;
import com.eyow.weather.R;
import com.eyow.weather.data.remote.model.DailyForecastEntity;
import com.eyow.weather.data.remote.model.ForecastViewModel;

import java.util.List;

/**
 * Created by lsl on 2016/10/21.
 */

public class ForecastAdapter extends RecyclerView.Adapter<ForecastAdapter.ViewHolder> {

    private List<DailyForecastEntity> forecasts;


    public ForecastAdapter(List<DailyForecastEntity> forecasts) {
        this.forecasts = forecasts;
    }


    public void setForecasts(List<DailyForecastEntity> forecasts) {
        this.forecasts = forecasts;
    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        ViewDataBinding binding = DataBindingUtil.inflate(LayoutInflater.from(parent.getContext()),
                R.layout.item_forecast, parent, false);
        return new ViewHolder(binding);
    }


    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        final ForecastViewModel forecast = new ForecastViewModel(forecasts.get(position));
        ViewDataBinding viewDataBinding = holder.getViewDataBinding();
        viewDataBinding.setVariable(BR.forecast, forecast);
        viewDataBinding.executePendingBindings();
    }


    @Override
    public int getItemCount() {
        return forecasts != null ? forecasts.size() : 0;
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
