package com.lyra.stacky.util

import android.view.View

fun popAnimation(view: View) {
    view.animate()
        .scaleX(0.85f)
        .scaleY(0.85f)
        .setDuration(70)
        .withEndAction {
            view.animate()
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(70)
                .start()
        }
        .start()
}
