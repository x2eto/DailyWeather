package com.eyow.daily.ui.reading;

import com.google.android.material.tabs.TabLayout;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/7/9 0009
 */
public class TabDelegate implements TabLayout.OnTabSelectedListener {
    private Listener listener;

    public TabDelegate(Listener listener) {
        this.listener = listener;
    }

    @Override
    public void onTabSelected(TabLayout.Tab tab) {
        listener.onTabSelected(tab);
    }

    @Override
    public void onTabUnselected(TabLayout.Tab tab) {

    }

    @Override
    public void onTabReselected(TabLayout.Tab tab) {

    }

    public interface Listener {
        void onTabSelected(TabLayout.Tab tab);
    }
}
