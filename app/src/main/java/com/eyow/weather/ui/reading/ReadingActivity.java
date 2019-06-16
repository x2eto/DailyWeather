package com.eyow.weather.ui.reading;

import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.data.repository.ReadingRepository;
import com.eyow.weather.utils.ActivityUtils;

public class ReadingActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reading);
        Toolbar toolbar = findViewById(R.id.toolbar_reading);
        bindToolbar(toolbar);
        ReadingFragment fragment = (ReadingFragment) getSupportFragmentManager().findFragmentById(R.id.contentFrame);
        if (fragment == null) {
            // Create the fragment
            fragment = ReadingFragment.newInstance();
            ActivityUtils.addFragmentToActivity(
                    getSupportFragmentManager(), fragment, R.id.contentFrame);
        }
        ReadingPresenter presenter = new ReadingPresenter(new ReadingRepository(), fragment);
        fragment.setPresenter(presenter);
    }


    @Override
    public boolean canBack() {
        return true;
    }
}
