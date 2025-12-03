package com.lyra.stacky.util

import android.content.Context
import androidx.annotation.OptIn
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer

object VideoPlayerPool {
    // Reutiliza 1 player por Activity si quieres (simple y estable)
    @Volatile private var player: ExoPlayer? = null
    private var lastPlayWhenReady: Boolean = false


    @OptIn(UnstableApi::class)
    fun get(context: Context, targetBufferMB: Int = 20): ExoPlayer {
        return player ?: synchronized(this) {
            player ?: buildPlayer(context, targetBufferMB).also { player = it }
        }
    }

    fun getOrNull(): ExoPlayer? = player

    fun pauseGlobal() {
        player?.let {
            lastPlayWhenReady = it.playWhenReady
            it.playWhenReady = false
        }
    }

    fun maybeResumedGlobal() {
        if (lastPlayWhenReady) player?.playWhenReady = true
    }

    @OptIn(UnstableApi::class)
    private fun buildPlayer(context: Context, targetBufferMB: Int): ExoPlayer {
        val app = context.applicationContext
        val existing = player
        if (existing != null) return existing

        val loadControl = DefaultLoadControl.Builder()
            .setBufferDurationsMs(
                /* minBufferMs = */ 5_000,
                /* maxBufferMs = */ 45_000,
                /* bufferForPlaybackMs = */ 750,
                /* bufferForPlaybackAfterRebufferMs = */ 1_750
            )
            .setTargetBufferBytes(targetBufferMB * 1024 * 1024) // aprox “MB”
            .build()

        return ExoPlayer.Builder(app)
            .setLoadControl(loadControl)
            .build().also { player = it }
    }

    fun release() {
        player?.release()
        player = null
    }
}
