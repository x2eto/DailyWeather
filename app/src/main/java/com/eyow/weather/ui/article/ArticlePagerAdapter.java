package com.eyow.weather.ui.article;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/11 0011
 */
public class ArticlePagerAdapter extends FragmentPagerAdapter {

    private String[] categories;
    private ArticlePresenter articlePresenter;

    ArticlePagerAdapter(FragmentManager fm, ArticlePresenter presenter) {
        super(fm);
        this.articlePresenter = presenter;
        this.categories = presenter.getCategories();
    }


    @Override
    public Fragment getItem(int position) {
        ArticleFragment frag = ArticleFragment.newInstance(categories[position]);
        frag.setPresenter(articlePresenter);
        return frag;
    }


    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        return categories[position];
    }


    @Override
    public int getCount() {
        return categories.length;
    }
}