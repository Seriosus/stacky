package com.lyra.stacky.postDetailComponent

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.annotation.OptIn
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.ui.PlayerView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.CircularProgressDrawable
import com.lyra.stacky.R
import com.lyra.stacky.extension.loadImageInto
import com.lyra.stacky.postsComponent.PostMedia
import com.lyra.stacky.postsComponent.PostMediaType
import androidx.media3.exoplayer.ExoPlayer
import com.google.android.material.imageview.ShapeableImageView
import com.lyra.stacky.extension.isMostlyVisible
import com.lyra.stacky.testData.FastFeedItem
import com.lyra.stacky.testData.MediaAssetType
import com.lyra.stacky.testData.MediaEntity

class PostMediaAdapter(
    private var media: MutableList<MediaEntity>,
    private val recyclerView: RecyclerView,
    private val providePlayer: (Context) -> ExoPlayer,
    private val onClickImage: (MediaEntity) -> Unit,
    private val onClickVideo: (VideoViewHolder, MediaEntity, Long) -> Unit, // ← posición en ms
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_IMAGE = 1
        private const val VIEW_VIDEO = 2
    }

    private val lastPositions = mutableMapOf<String, Long>()
    private var activeHolder: VideoViewHolder? = null


    init {
        setHasStableIds(true)
//        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
//            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
//                for (i in 0 until rv.childCount) {
//                    (rv.getChildViewHolder(rv.getChildAt(i)) as? VideoViewHolder)
//                        ?.playPauseByVisibility()
//                }
//            }
//        })

        recyclerView.addOnScrollListener(object: RecyclerView.OnScrollListener() {
            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                rebindToBestVisible()
            }
        })
    }

    override fun getItemId(position: Int) = media[position].id.hashCode().toLong()
    override fun getItemCount() = media.size
    override fun getItemViewType(position: Int) = when (media[position].type) {
        MediaAssetType.IMAGE -> VIEW_IMAGE
        MediaAssetType.VIDEO -> VIEW_VIDEO
    }

    // ----- ViewHolders (INNER) -----
    inner class ImageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageItem: ShapeableImageView = view.findViewById(R.id.imageMediaItem)
        fun bind(item: MediaEntity) {
            val loader = CircularProgressDrawable(itemView.context).apply {
                strokeWidth = 6f; centerRadius = 32f
                setColorSchemeColors(ContextCompat.getColor(itemView.context, R.color.white2))
                start()
            }
            imageItem.loadImageInto(
                url = item.url,
                placeholderDrawable = loader,
                centerInside = true,
            )
            imageItem.setOnClickListener { onClickImage(item) }
        }
    }

    inner class VideoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val playerView: PlayerView = view.findViewById(R.id.playerView)
        private val badge: View = view.findViewById(R.id.playingBadge)
        private var listener: Player.Listener? = null


        private var mediaId: String? = null
        private var url: String? = null

        private val blinkAnim by lazy {
            AnimationUtils.loadAnimation(itemView.context, R.anim.blink)
        }

        fun visibleArea(): Int {
            val r = android.graphics.Rect()
            if (!itemView.getGlobalVisibleRect(r)) return 0
            return r.width() * r.height()
        }

        fun attachPlayerSurface() {
            val p = providePlayer(itemView.context)
            playerView.player = p
            // NO vuelvas a setMediaItem si ya está el mismo URL, evita p.stop() innecesarios.
            // Solo play/seek si hace falta:
            playPauseByVisibility()
        }

        fun detachPlayerSurface() {
            val p = playerView.player ?: return
            mediaId?.let { lastPositions[it] = p.currentPosition }
            playerView.player = null // 👈 suelta la superficie sin parar el player
        }


        @OptIn(UnstableApi::class)
        fun bind(item: MediaEntity) {
            mediaId = item.id
            url = item.url

            badge.startAnimation(blinkAnim)

            val player = providePlayer(itemView.context)

            playerView.player = player
            player.repeatMode = Player.REPEAT_MODE_ALL
            player.volume = 0f
            player.videoScalingMode = androidx.media3.common.C.VIDEO_SCALING_MODE_SCALE_TO_FIT_WITH_CROPPING

            val current = player.currentMediaItem?.localConfiguration?.uri?.toString()
            if (current != item.url) {
                player.setMediaItem(MediaItem.fromUri(item.url))
                player.prepare()
            }

            lastPositions[item.id]?.let { if (it > 0) player.seekTo(it) }

            player.addListener(object : Player.Listener {
                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    badge.visibility = if (isPlaying) View.VISIBLE else View.INVISIBLE
                }
            })

            itemView.setOnClickListener {
                val pos = player.currentPosition
                lastPositions[item.id] = pos
                onClickVideo(this@VideoViewHolder, item, pos)
            }

            playPauseByVisibility()
        }

        fun onAttach() = playPauseByVisibility()

        fun onDetach() {
            val p = playerView.player ?: return
            mediaId?.let { lastPositions[it] = p.currentPosition }
            p.pause()
        }

        fun playPauseByVisibility() {
            val p = playerView.player ?: return
            if (itemView.isMostlyVisible(0.6f)) {
                mediaId?.let { lastPositions[it]?.also { pos -> if (pos > 0) p.seekTo(pos) } }
                if (!p.isPlaying) p.play()
            } else {
                mediaId?.let { lastPositions[it] = p.currentPosition }
                p.pause()
            }
        }
    }
    // -------------------------------

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inf = LayoutInflater.from(parent.context)
        val view = when (viewType) {
            VIEW_IMAGE -> inf.inflate(R.layout.item_post_image_recycler, parent, false)
            VIEW_VIDEO -> inf.inflate(R.layout.item_post_video_recycler, parent, false)
            else -> error("Unknown viewType $viewType")
        }
        // altura: cuadrado si <4; sino mitad (grid 2xN)
        view.layoutParams = view.layoutParams.apply {
            height = if (media.size < 4) parent.width else parent.width / 2
        }
        return when (viewType) {
            VIEW_IMAGE -> ImageViewHolder(view)
            VIEW_VIDEO -> VideoViewHolder(view)
            else -> error("Unknown viewType $viewType")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is ImageViewHolder -> holder.bind(media[position])
            is VideoViewHolder -> holder.bind(media[position])
        }
    }

    override fun onViewAttachedToWindow(holder: RecyclerView.ViewHolder) {
        super.onViewAttachedToWindow(holder)
        if (holder is VideoViewHolder) holder.onAttach()
    }

    override fun onViewDetachedFromWindow(holder: RecyclerView.ViewHolder) {
        super.onViewDetachedFromWindow(holder)
        if (holder is VideoViewHolder) holder.onDetach()
    }

    private fun pickBestVisibleHolder(): VideoViewHolder? {
        var best: VideoViewHolder? = null
        var bestArea = 0
        for (i in 0 until recyclerView.childCount) {
            val h = recyclerView.getChildViewHolder(recyclerView.getChildAt(i))
            if (h is VideoViewHolder) {
                val area = h.visibleArea()
                if (area > bestArea) { bestArea = area; best = h }
            }
        }
        return best
    }

    fun rebindToBestVisible() {
        val best = pickBestVisibleHolder()
        if (best == activeHolder) {
            activeHolder?.playPauseByVisibility()
            return
        }
        activeHolder?.detachPlayerSurface()
        best?.attachPlayerSurface()
        activeHolder = best
    }

    fun updateData(newMedia: List<MediaEntity>) {
        val diffResult = DiffUtil.calculateDiff(object : DiffUtil.Callback() {
            override fun getOldListSize(): Int = media.size
            override fun getNewListSize(): Int = newMedia.size

            override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean =
                media[oldItemPosition].id == newMedia[newItemPosition].id

            override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean =
                media[oldItemPosition] == newMedia[newItemPosition]
        })

        media.apply {
            clear()
            addAll(newMedia)
        }

        diffResult.dispatchUpdatesTo(this)
    }
}