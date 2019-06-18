package com.eyow.weather.ui.reading;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseFragment;
import com.eyow.weather.databinding.FragmentReadingBinding;

import javax.inject.Singleton;

@Singleton
public class ReadingFragment extends BaseFragment {

    private static final String ARG_SECTION_NUMBER = "section_number";

    private String param;

    private FragmentReadingBinding binding;

    public ReadingFragment() { }


    public static ReadingFragment newInstance(String index) {
        ReadingFragment fragment = new ReadingFragment();
        Bundle bundle = new Bundle();
        bundle.putString(ARG_SECTION_NUMBER, index);
        fragment.setArguments(bundle);
        return fragment;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        param = getArguments().getString(ARG_SECTION_NUMBER);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_reading, container, false);
        return binding.getRoot();
    }


    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

    }


}
