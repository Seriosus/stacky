package com.lyra.stacky

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ImageButton
import android.widget.SeekBar
import androidx.annotation.OptIn
import androidx.media3.common.C.TIME_UNSET
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.lyra.stacky.util.VideoPlayerPool

class PostVideoViewerActivity : BaseActivity(R.layout.activity_post_video_viewer, false) {

    private lateinit var player: ExoPlayer
    private lateinit var playerView: PlayerView
    private lateinit var btnPlayPause: ImageButton
    private lateinit var seek: SeekBar
    private lateinit var vol: SeekBar
    private val handler = Handler(Looper.getMainLooper())

    private var isSeeking = false
    private var pendingSeekPos: Long? = null
    private var isAdjustingVolume = false

    private lateinit var controls: View
    private val uiHandler = Handler(Looper.getMainLooper())
    private val hideUi = Runnable { controls.visibility = View.GONE }

    private fun kickAutoHide() {
        controls.visibility = View.VISIBLE
        uiHandler.removeCallbacks(hideUi)
        uiHandler.postDelayed(hideUi, 2500)
    }

    @OptIn(UnstableApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val url = intent.getStringExtra("MEDIA_URL") ?: return
        val startPos = intent.getLongExtra("VIDEO_SEEK_POSITION", 0L)

        controls = findViewById(R.id.controls)
        playerView = findViewById(R.id.playerView)
        btnPlayPause = findViewById(R.id.btnPlayPause)
        seek = findViewById(R.id.seek)
        vol = findViewById(R.id.vol)

        player = VideoPlayerPool.get(this)
        playerView.player = null
        PlayerView.switchTargetView(player, null, playerView)

        if (player.volume == 0f) {
            player.volume = 1f
        }

        val currentUrl = player.currentMediaItem?.localConfiguration?.uri?.toString()
        if (currentUrl != url) {
            // Distinto item → ahora sí carga
            player.setMediaItem(MediaItem.fromUri(url))
            player.prepare()
            if (startPos > 0) player.seekTo(startPos)
            player.playWhenReady = true
        } else {
            // Mismo item → NO prepare. Opcional: si te pasé un startPos más nuevo:
            if (startPos > player.currentPosition) player.seekTo(startPos)
            // Deja que siga como venía (playing/paused), sin tocar buffer
        }


//        player.setMediaItem(MediaItem.fromUri(url))
//        player.prepare()
//        if (startPos > 0) player.seekTo(startPos)
//        player.play()

        playerView.setOnClickListener { kickAutoHide() }
        controls.setOnTouchListener { v, _ ->
            kickAutoHide()
            v.performClick()
            false
        }

        controls.setOnClickListener {
            // si quieres que también se ejecute kickAutoHide en clicks "reales"
            kickAutoHide()
        }

        // Botón play/pause sincronizado
        player.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                btnPlayPause.setImageResource(
                    if (isPlaying) R.drawable.ic_pause else R.drawable.ic_play_arrow
                )
                kickAutoHide()
            }
        })

        btnPlayPause.setOnClickListener {
            if (player.isPlaying) player.pause() else player.play()
        }

        // Control de volumen refinado
        vol.max = 100
        vol.progress = (player.volume * 100).toInt()
        vol.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, p: Int, fromUser: Boolean) {
                if (fromUser) {
                    player.volume = p / 100f
                }
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {
                isAdjustingVolume = true
            }
            override fun onStopTrackingTouch(sb: SeekBar?) {
                isAdjustingVolume = false
            }
        })

        // Control de progreso refinado
        seek.max = 1000
        seek.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, p: Int, fromUser: Boolean) {
                if (fromUser) {
                    pendingSeekPos = ((p / 1000f) * player.duration).toLong()
                }
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {
                isSeeking = true
            }
            override fun onStopTrackingTouch(sb: SeekBar?) {
                isSeeking = false
                pendingSeekPos?.let { player.seekTo(it) }
            }
        })

        // Loop de actualización UI
        handler.post(object : Runnable {
            override fun run() {
                val dur = player.duration
                if (!isSeeking && dur > 0 && dur != TIME_UNSET) {
                    seek.progress = ((player.currentPosition / dur.toFloat()) * 1000).toInt()
                }
                if (!isAdjustingVolume) {
                    vol.progress = (player.volume * 100).toInt()
                }
                handler.postDelayed(this, 300)
            }
        })

        kickAutoHide()
    }

    override fun onResume() {
        super.onResume()
        val player = VideoPlayerPool.get(this)
        player.play()
        player.volume = 1f
    }

    override fun onPause() {
        super.onPause()
        val player = VideoPlayerPool.get(this)
        player.volume = 0f
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
        // player.release() si no usas pool compartido
        uiHandler.removeCallbacks(hideUi)
        // Si quieres, repite el mute aquí como seguro adicional
        VideoPlayerPool.get(this).volume = 0f
    }
}

