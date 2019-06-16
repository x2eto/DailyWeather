package com.eyow.weather.ui.reading;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import com.eyow.weather.R;
import com.eyow.weather.base.BaseFragment;
import com.eyow.weather.data.remote.model.Category;
import com.eyow.weather.data.remote.model.Channel;
import com.eyow.weather.data.remote.model.Feed;
import com.eyow.weather.databinding.FragmentReadingBinding;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 */
public class ReadingFragment extends BaseFragment implements ReadingContract.View {

    private ReadingContract.Presenter mPresenter;
    private FragmentReadingBinding binding;


    public ReadingFragment() { }


    public static ReadingFragment newInstance() {return new ReadingFragment();}


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_reading, container, false);
        return binding.getRoot();
    }


    @Override public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mPresenter.loadCategory();
    }


    @Override public void showCategory(List<Category> categories) {

    }


    @Override public void showChannel(List<Channel> channel) {

    }


    @Override public void showFeeds(List<Feed> feeds) {

    }


    @Override public void setPresenter(ReadingContract.Presenter presenter) {
        mPresenter = presenter;
    }
}
