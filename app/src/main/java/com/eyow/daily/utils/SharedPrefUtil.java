package com.eyow.daily.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import com.google.gson.Gson;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/8/9
 */
public class SharedPrefUtil {
    private Gson gson;
    private SharedPreferences preferences;

    public SharedPrefUtil(Gson gson, SharedPreferences preferences) {
        this.gson = gson;
        this.preferences = preferences;
    }

    public String getString(String key, final String defaultValue) {
        return preferences.getString(key, defaultValue);
    }

    public void setString(final String key, final String value) {
        SharedPreferences.Editor edit = preferences.edit();
        edit.putString(key, value);
        edit.commit();
    }

    public <T> T getObject(final String key, final Class<T> classOfT) {
        String data = this.getString(key, null);
        return data == null ? null : gson.fromJson(data, classOfT);
    }

    public void setObject(final String key, final Object value) {
        this.setString(key, gson.toJson(value));
    }

    public boolean getBoolean(Context context, final String key, final boolean defaultValue) {
        final SharedPreferences settings = PreferenceManager
                .getDefaultSharedPreferences(context);
        return settings.getBoolean(key, defaultValue);
    }

    public boolean hasKey(Context context, final String key) {
        return PreferenceManager.getDefaultSharedPreferences(context).contains(key);
    }

    public void setBoolean(Context context, final String key, final boolean value) {
        final SharedPreferences settings = PreferenceManager
                .getDefaultSharedPreferences(context);
        settings.edit().putBoolean(key, value).apply();
    }

    public void setInt(Context context, final String key, final int value) {
        final SharedPreferences settings = PreferenceManager
                .getDefaultSharedPreferences(context);
        settings.edit().putInt(key, value).apply();
    }

    public int getInt(Context context, final String key, final int defaultValue) {
        final SharedPreferences settings = PreferenceManager
                .getDefaultSharedPreferences(context);
        return settings.getInt(key, defaultValue);
    }

    public void setFloat(Context context, final String key, final float value) {
        final SharedPreferences settings = PreferenceManager
                .getDefaultSharedPreferences(context);
        settings.edit().putFloat(key, value).apply();
    }

    public float getFloat(Context context, final String key, final float defaultValue) {
        final SharedPreferences settings = PreferenceManager
                .getDefaultSharedPreferences(context);
        return settings.getFloat(key, defaultValue);
    }

    public void setLong(Context context, final String key, final long value) {
        final SharedPreferences settings = PreferenceManager
                .getDefaultSharedPreferences(context);
        settings.edit().putLong(key, value).apply();
    }

    public long getLong(Context context, final String key, final long defaultValue) {
        final SharedPreferences settings = PreferenceManager
                .getDefaultSharedPreferences(context);
        return settings.getLong(key, defaultValue);
    }

    public void clear(Context context, final SharedPreferences p) {
        final SharedPreferences.Editor editor = p.edit();
        editor.clear();
        editor.apply();
    }
}
