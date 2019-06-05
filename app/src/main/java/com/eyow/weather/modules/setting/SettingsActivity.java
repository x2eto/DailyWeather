package com.eyow.weather.modules.setting;

import android.annotation.TargetApi;
import android.databinding.DataBindingUtil;
import android.os.Build;
import android.os.Bundle;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceFragment;
import android.preference.PreferenceManager;
import android.preference.SwitchPreference;
import android.widget.Toast;

import com.eyow.weather.R;
import com.eyow.weather.base.BaseActivity;
import com.eyow.weather.databinding.ActivitySettingBinding;


public class SettingsActivity extends BaseActivity {

    private static Preference.OnPreferenceChangeListener sBindPreferSummaryToValueListener = (preference, value) -> {
        String stringValue = value.toString();

        if (preference instanceof ListPreference) {

            ListPreference listPreference = (ListPreference) preference;
            int index = listPreference.findIndexOfValue(stringValue);

            preference.setSummary(
                    index >= 0
                            ? listPreference.getEntries()[index]
                            : null);
        } else {

            preference.setSummary(stringValue);
        }
        return true;
    };


    private static void bindPreferenceSummaryToValue(Preference preference) {
        preference.setOnPreferenceChangeListener(sBindPreferSummaryToValueListener);

        sBindPreferSummaryToValueListener.onPreferenceChange(preference,
                PreferenceManager
                        .getDefaultSharedPreferences(preference.getContext())
                        .getString(preference.getKey(), ""));
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySettingBinding binding = DataBindingUtil.setContentView(this, R.layout.activity_setting);
        bindToolbar(binding.toolbar);
        getFragmentManager().beginTransaction().replace(R.id.contentFrame, new SettingsFragment()).commit();
    }


    @Override
    public boolean canBack() {
        return true;
    }


    @TargetApi(Build.VERSION_CODES.HONEYCOMB)
    public static class SettingsFragment extends PreferenceFragment implements Preference.OnPreferenceClickListener {

        public static final String CLEAN_CACHE = "clean_cache";
        public static final String EXAMPLE_SWITCH = "example_switch";
        public static final String EXAMPLE_LIST = "example_list";

        private SwitchPreference switchPreference;
        private ListPreference listPreference;
        private Preference cleanCache;


        @Override
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            addPreferencesFromResource(R.xml.pref_general);
            switchPreference = (SwitchPreference) findPreference(EXAMPLE_SWITCH);

            listPreference = (ListPreference) findPreference(EXAMPLE_LIST);
            bindPreferenceSummaryToValue(listPreference);

            cleanCache = findPreference(CLEAN_CACHE);
            cleanCache.setOnPreferenceClickListener(this);
        }


        @Override
        public boolean onPreferenceClick(Preference preference) {
            if (preference == cleanCache) {
                Toast.makeText(getActivity(), "清除缓存", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
    }
}
