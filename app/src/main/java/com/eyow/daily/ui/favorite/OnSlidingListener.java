package com.eyow.daily.ui.favorite;

import android.view.View;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/25 0025
 */
public interface OnSlidingListener {
    void onMenuIsOpen(View view);

    void onDownOrMove(RecyclerItemView recycler);
}
