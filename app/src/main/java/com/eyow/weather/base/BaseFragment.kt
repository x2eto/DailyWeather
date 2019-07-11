package com.eyow.weather.base

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.Toast

/**
 * A simple [Fragment] subclass.
 */
abstract class BaseFragment : androidx.fragment.app.Fragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    fun toast(context: Context, txt: String) {
        Toast.makeText(context, txt, Toast.LENGTH_SHORT).show()
    }
}
