package com.eyow.weather.ui;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.ActionBar;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import com.eyow.weather.R;
import java.util.ArrayList;

public class SettingsActivity extends BaseActivity {

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }

        FloatingActionButton fab = (FloatingActionButton) findViewById(
                R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action",
                        Snackbar.LENGTH_LONG).setAction("Action", null).show();
            }
        });
    }


    @Override public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


    public boolean checkSelfPermissions(String... permissions) {
        ArrayList<String> lackPermissions = new ArrayList<>();
        for (String permission : permissions) {
            if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                lackPermissions.add(permission);
            }
        }

        if (!lackPermissions.isEmpty()) {
            return false;
        }
        else {
            return true;
        }
    }

    void parceltest(){
        Parcel parcel = Parcel.obtain();
        parcel.writeInt(1);
        parcel.writeInt(2);
        parcel.writeInt(3);


        //不调用parcel.setDataPosition(i)读不出实际内容
        //System.out.println("----------------" + parcel.readInt());

        int size = parcel.dataSize();
        Log.d("parcel", "--------- " + size);
        int i = 0;
        while (i <= size ) {
            parcel.setDataPosition(i);
            int cur = parcel.readInt();
            Log.d("parcel", "--------- " + cur);
            i+=4;
        }
    }
}
