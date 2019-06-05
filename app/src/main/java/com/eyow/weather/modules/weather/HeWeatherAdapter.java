package com.eyow.weather.modules.weather;

import android.content.Context;
import android.databinding.DataBindingUtil;
import android.databinding.ViewDataBinding;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import com.eyow.weather.R;
import com.eyow.weather.BR;
import com.eyow.weather.data.entity.DailyForecastEntity;
import com.eyow.weather.data.entity.HeWeather;
import com.eyow.weather.data.entity.NowWeatherViewModel;
import com.eyow.weather.data.entity.SuggestionEntity;
import com.eyow.weather.databinding.ItemVerticalListBinding;

import java.util.ArrayList;
import java.util.List;


/**
 * Created by lsl on 2017/1/22.
 */
public class HeWeatherAdapter extends RecyclerView.Adapter {

    private final int TYPE_ONE = 0;
    private final int TYPE_TWO = 1;
    private final int TYPE_THREE = 2;

    private HeWeather mHeWeather;


    public HeWeatherAdapter() {}


    public void setData(HeWeather weather) {
        this.mHeWeather = weather;
        notifyDataSetChanged();
    }


    @Override
    public int getItemCount() {
        return mHeWeather != null ? 3 : 0;
    }


    @Override
    public int getItemViewType(int position) {
        if (position == TYPE_ONE) {
            return TYPE_ONE;
        }
        if (position == TYPE_TWO) {
            return TYPE_TWO;
        }
        if (position == TYPE_THREE) {
            return TYPE_THREE;
        }

        return super.getItemViewType(position);
    }





    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        switch (viewType) {
            case TYPE_ONE:
                return new NowWeatherViewHolder(
                        DataBindingUtil.inflate(inflater, R.layout.item_now_weather, parent, false));
            case TYPE_TWO:
                ItemVerticalListBinding binding = DataBindingUtil.inflate(inflater, R.layout.item_vertical_list, parent,
                        false);
                return new ForecastViewHolder(parent.getContext(), binding);
            case TYPE_THREE:
                return new SuggestionViewHolder(
                        DataBindingUtil.inflate(inflater, R.layout.item_suggestion, parent, false));
        }
        return null;
    }


    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        if (mHeWeather == null) {
            return;
        }
        int itemType = getItemViewType(position);
        switch (itemType) {
            case TYPE_ONE:
                ((NowWeatherViewHolder) holder).bind(mHeWeather);
                break;
            case TYPE_TWO:
                ((ForecastViewHolder) holder).bind(mHeWeather);
                break;
            case TYPE_THREE:
                ((SuggestionViewHolder) holder).bind(mHeWeather);
                break;
            default:
                break;
        }
    }


    /**
     * 当前天气情况
     */
    class NowWeatherViewHolder extends RecyclerView.ViewHolder {

        private final ViewDataBinding binding;


        public NowWeatherViewHolder(ViewDataBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(HeWeather weather) {
            NowWeatherViewModel nowWeather = new NowWeatherViewModel(weather);
            binding.setVariable(BR.weather, nowWeather);
            binding.executePendingBindings();
        }
    }

    /**
     * 当日建议
     */
    class SuggestionViewHolder extends RecyclerView.ViewHolder {

        private final ViewDataBinding binding;


        public SuggestionViewHolder(ViewDataBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        public void bind(HeWeather weather) {
            SuggestionEntity suggestionEntity = weather.suggestion;
            binding.setVariable(BR.suggestion, suggestionEntity);
            binding.executePendingBindings();
        }
    }

    /**
     * 未来天气
     */
    class ForecastViewHolder extends RecyclerView.ViewHolder {

        private ForecastAdapter adapter;


        public ForecastViewHolder(Context context, ItemVerticalListBinding binding) {
            super(binding.getRoot());
            LinearLayoutManager layoutManager = new LinearLayoutManager(context);
            layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
            binding.forecastList.setLayoutManager(layoutManager);
            adapter = new ForecastAdapter(new ArrayList<DailyForecastEntity>(0));
            binding.forecastList.setAdapter(adapter);
        }


        public void bind(HeWeather weather) {
            List<DailyForecastEntity> dailyForecast = weather.dailyForecast;
            adapter.setForecasts(dailyForecast);
            adapter.notifyDataSetChanged();
        }
    }
}
