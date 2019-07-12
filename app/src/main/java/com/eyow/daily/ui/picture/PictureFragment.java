package com.eyow.daily.ui.picture;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.eyow.daily.R;
import com.eyow.daily.base.BaseFragment;


public class PictureFragment extends BaseFragment {


    public PictureFragment() {
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        return inflater.inflate(R.layout.fragment_picture, container, false);
    }

}
