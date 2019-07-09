package com.eyow.daily.ui.reading;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.eyow.daily.data.local.entity.CategoryEntity;

import java.util.List;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/9
 */
public class ReadingPagerAdapter extends FragmentPagerAdapter {

    private List<CategoryEntity> categories;

    ReadingPagerAdapter(FragmentManager fm, List<CategoryEntity> list) {
        super(fm);
        categories = list;
    }


    @Override
    public Fragment getItem(int position) {
        return ReadingFragment.newInstance(categories.get(position).enName);
    }


    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        return categories.get(position).name;
    }


    @Override
    public int getCount() {
        return categories.size();
    }
}
