package com.eyow.weather.ui.setting;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import androidx.databinding.DataBindingUtil;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseFragment;
import com.eyow.weather.databinding.FragmentSettingBinding;

import java.util.ArrayList;
import java.util.List;


public class SettingsFragment extends BaseFragment implements SettingAdapter.Action {

    private String[] settingTitles = {"测试一", "测试二", "测试三"};
    private int[] settingIcons = {
            R.drawable.ic_color_lens_black_24dp,
            R.drawable.ic_settings_black_24dp,
            R.drawable.ic_description_black_24dp,};


    private FragmentSettingBinding binding;

    public static SettingsFragment newInstance() {
        return new SettingsFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_setting, container, false);
        setupRecyclerView();
        return binding.getRoot();
    }

    private void setupRecyclerView() {
        SettingAdapter adapter = new SettingAdapter(new ArrayList<>(), this);
        binding.rvSetting.setHasFixedSize(true);
        binding.rvSetting.setAdapter(adapter);

        List<SetBean> list = createData();
        adapter.setData(list);
    }


    @Override
    public void onItemClick(SetBean item) {
        toast(getContext(), "点击" + item.title);
    }

    @Override
    public void onRightClick(SetBean item) {
        toast(getContext(), "右点击" + item.title);
    }

    private void changeTheme() {

    }

    private void cleanCollection() {

    }

    private List<SetBean> createData() {
        List<SetBean> list = new ArrayList<>();
        for (int i = 0; i < settingTitles.length; i++) {
            SetBean bean = new SetBean().uid(i)
                    .title(settingTitles[i])
                    .icon(settingIcons[i]);
            list.add(bean);
        }
        return list;
    }
}
