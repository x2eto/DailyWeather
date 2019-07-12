package com.eyow.daily.ui.reading;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.eyow.daily.data.local.entity.CategoryEntity;
import com.eyow.daily.ui.reading.article.ArticleFragment;

import java.util.List;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/12 0012
 */
public class ReadingPagerAdapter extends FragmentPagerAdapter {
    List<CategoryEntity> categories;

    ReadingPagerAdapter(FragmentManager fm, List<CategoryEntity> categories) {
        super(fm);
        this.categories = categories;
    }


    @Override
    public Fragment getItem(int position) {
        return ArticleFragment.newInstance(categories.get(position).enName);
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
