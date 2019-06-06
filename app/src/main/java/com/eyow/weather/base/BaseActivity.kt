package com.eyow.weather.base

import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar


/**
 * Created by adve on 2016/7/4.
 */
abstract class BaseActivity : AppCompatActivity() {

    open fun canBack(): Boolean {
        return false
    }

    fun bindToolbar(toolbar: Toolbar) {
        setSupportActionBar(toolbar)
        if (canBack()) {
            val actionBar = supportActionBar
            actionBar?.setDisplayHomeAsUpEnabled(true)
        }
    }


    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
