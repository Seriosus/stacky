package com.lyra.stacky

import android.annotation.SuppressLint
import android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
import android.os.Bundle
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.lyra.stacky.testData.FakeAPI

abstract class BaseActivity(@LayoutRes private val layoutRes: Int, private val forcePortrait: Boolean = true): AppCompatActivity() {
    @SuppressLint("SourceLockedOrientationActivity")
    override fun onCreate(savedInstanceState: Bundle?) {
        if (forcePortrait) {
            requestedOrientation = SCREEN_ORIENTATION_PORTRAIT
        }
        FakeAPI.initialize()
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(layoutRes)

    }

    fun isPortrait(): Boolean {
        val metrics = resources.displayMetrics
        return metrics.heightPixels > metrics.widthPixels
    }
}