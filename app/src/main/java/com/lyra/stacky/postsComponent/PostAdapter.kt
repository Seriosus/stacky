package com.lyra.stacky.postsComponent

import android.annotation.SuppressLint
import android.content.res.Resources
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lyra.stacky.R
import java.util.*
import androidx.core.graphics.toColorInt
import androidx.recyclerview.widget.DiffUtil
import androidx.swiperefreshlayout.widget.CircularProgressDrawable
import com.lyra.stacky.extension.loadImageInto
import com.lyra.stacky.extension.takeOnDPI
import com.lyra.stacky.testData.FastFeedItem
import com.lyra.stacky.util.timestampToText


class PostAdapter(
    private var posts: MutableList<FastFeedItem>,
    private val reciclerView: RecyclerView,
    private val onClick: (FastFeedItem) -> Unit,
): RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    init {
        setHasStableIds(true)
    }

    override fun getItemId(position: Int): Long {
        return posts[position].post.id.hashCode().toLong()
    }

    inner class PostViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val imageBackground: ImageView = view.findViewById(R.id.imageBackground)
        val caption: TextView = view.findViewById(R.id.postCaption)
        val timestamp: TextView = view.findViewById(R.id.postTimestamp)
        val userPhoto: ShapeableImageView = view.findViewById(R.id.postUserPhoto)
        val textLayout: LinearLayout = view.findViewById(R.id.postTextLayout)
        val blackOverlay: View = view.findViewById(R.id.blackOverlay)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post_recycler,parent, false)

        val layoutParams = view.layoutParams
        layoutParams.height = parent.measuredWidth / 2 + 200
        view.layoutParams = layoutParams

        return PostViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val fastFeedItem = posts[position]

        val dpi = Resources.getSystem().displayMetrics.densityDpi.toFloat()

        holder.timestamp.text = "posted ${timestampToText(fastFeedItem.post.createdAt)}"

        val loaderUserPhoto = CircularProgressDrawable(holder.itemView.context).apply {
            strokeWidth = 6f
            centerRadius = 32f
            setColorSchemeColors(ContextCompat.getColor(holder.itemView.context, R.color.white2))
            start()
        }

        holder.userPhoto.loadImageInto(
            url = fastFeedItem.author.avatarUrl,
            placeholderDrawable = loaderUserPhoto,
            centerInside = false
        )

        // 🧼 Reseteo base: MODO IMAGEN
        holder.imageBackground.setImageDrawable(null)
        holder.imageBackground.visibility = View.GONE // 🔥 default: lo activás si hay imagen

        holder.textLayout.setPadding(5, 5, 5, 5) // como en el XML original
        holder.textLayout.layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT
        holder.textLayout.background = ContextCompat.getDrawable(holder.itemView.context, R.drawable.bg_bottom_overlay)

        holder.blackOverlay.setBackgroundColor("#4E000000".toColorInt()) // overlay semitransparente default

        holder.caption.gravity = Gravity.START or Gravity.TOP
        holder.caption.maxLines = 2
        (holder.caption.layoutParams as LinearLayout.LayoutParams).apply {
            weight = 0f
            gravity = Gravity.START or Gravity.TOP
            holder.caption.layoutParams = this
        }

        if (fastFeedItem.post.thumbnailUrl != null) {
            val caption = fastFeedItem.post.body.takeOnDPI(baseChars = 200f, dpiGamma = 0.7f, fontScaleGamma = 0.7f)
            holder.caption.text = caption
            Log.d("STACKYAPP", "DPI -> $dpi --- ${caption?.length} -> $caption")

            holder.imageBackground.visibility = View.VISIBLE
            val loaderPhotoBackground = CircularProgressDrawable(holder.itemView.context).apply {
                strokeWidth = 6f
                centerRadius = 32f
                setColorSchemeColors(ContextCompat.getColor(holder.itemView.context, R.color.white2))
                start()
            }

            holder.imageBackground.loadImageInto(
                url = fastFeedItem.post.thumbnailUrl,
                placeholderDrawable = loaderPhotoBackground,
                centerInside = false
            )
        } else {
            val caption = fastFeedItem.post.body.takeOnDPI(baseChars = 200f, dpiGamma = 1f, fontScaleGamma = 1f)
            holder.caption.text = caption
            Log.d("STACKYAPP", "DPI -> $dpi --- ${caption?.length} -> $caption")

            holder.imageBackground.visibility = View.GONE

            val layoutParams = holder.textLayout.layoutParams
            layoutParams.height = LinearLayout.LayoutParams.MATCH_PARENT
            holder.textLayout.layoutParams = layoutParams
            holder.textLayout.setPadding(20, 0, 20, 0)

            holder.blackOverlay.setBackgroundColor("#030B0A".toColorInt())

            val drawable = ContextCompat.getDrawable(holder.itemView.context, R.drawable.bg_bottom_overlay)
                ?.mutate() as? GradientDrawable

            drawable?.setColor(Color.TRANSPARENT)
            holder.textLayout.background = drawable

            holder.caption.maxLines = 5
            holder.caption.gravity = Gravity.CENTER_VERTICAL
            (holder.caption.layoutParams as LinearLayout.LayoutParams).apply {
                weight = 1f
                gravity = Gravity.CENTER
                holder.caption.layoutParams = this
            }
        }

        holder.itemView.setOnClickListener {
            it.animate()
                .scaleX(1.1f)
                .scaleY(1.1f)
                .alpha(0.8f)
                .setDuration(150)
                .setInterpolator(DecelerateInterpolator())
                .withStartAction {
                    it.postDelayed({
                        onClick(fastFeedItem)
                    }, 100)
                }
                .withEndAction {
                    it.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .alpha(1f)
                        .setDuration(100)
                        .start()
                }
                .start()
        }
    }

    override fun getItemCount(): Int = posts.size

    fun updateData(newPosts: List<FastFeedItem>) {
        val diffResult = DiffUtil.calculateDiff(object : DiffUtil.Callback() {
            override fun getOldListSize(): Int = posts.size
            override fun getNewListSize(): Int = newPosts.size

            override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean =
                posts[oldItemPosition].post.id == newPosts[newItemPosition].post.id

            override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean =
                posts[oldItemPosition] == newPosts[newItemPosition]
        })

        // 🔥 En vez de cambiar la referencia...
        posts.apply {
            clear()
            addAll(newPosts)
        }

        diffResult.dispatchUpdatesTo(this)
    }
}