package com.lyra.stacky

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.swiperefreshlayout.widget.CircularProgressDrawable
import com.lyra.stacky.extension.loadImageInto

class PostImageViewerActivity: BaseActivity(R.layout.activity_post_image_viewer, false) {
    private lateinit var imageViewer: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        imageViewer = findViewById(R.id.imageViewer)
        init()
    }

    private fun init() {
        val mediaUrl = intent.getStringExtra("MEDIA_URL")
        if (mediaUrl == null) {
            Toast
                .makeText(this, "Could not load media", Toast.LENGTH_SHORT)
                .show()
            return finish()
        }

        val loaderPostPhoto = CircularProgressDrawable(this).apply {
            strokeWidth = 6f
            centerRadius = 32f
            setColorSchemeColors(ContextCompat.getColor(this@PostImageViewerActivity, R.color.white2))
            start()
        }
        
        imageViewer.loadImageInto(
            url = mediaUrl,
            placeholderDrawable = loaderPostPhoto,
        )

    }

    override fun finish() {
        super.finish()
        overridePendingTransition(R.anim.fade_in_fast, R.anim.slide_out_bottom)
    }
}