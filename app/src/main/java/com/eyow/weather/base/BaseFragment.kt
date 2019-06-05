package com.eyow.weather.base

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View

/**
 * A simple [Fragment] subclass.
 */
abstract class BaseFragment : androidx.fragment.app.Fragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }
}
