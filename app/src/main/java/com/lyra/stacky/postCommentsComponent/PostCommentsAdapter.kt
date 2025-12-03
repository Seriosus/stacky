package com.lyra.stacky.postCommentsComponent

import android.annotation.SuppressLint
import android.content.Context
import android.text.TextUtils
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.CircularProgressDrawable
import com.google.android.material.button.MaterialButton
import com.google.android.material.imageview.ShapeableImageView
import com.lyra.stacky.postsComponent.PostComment
import com.lyra.stacky.R
import com.lyra.stacky.extension.loadImageInto
import com.lyra.stacky.extension.toAbbrev
import com.lyra.stacky.testData.DetailedComment
import com.lyra.stacky.testData.ParentType
import com.lyra.stacky.util.TextExpander
import com.lyra.stacky.util.reactableStateInit
import com.lyra.stacky.util.timestampToText


class PostCommentsAdapter(
    private var comments: List<DetailedComment>,
    private val recyclerView: RecyclerView, // Unused by now
    private val onClickReplies: (DetailedComment) -> Unit,
    private val onClickSetCool: (DetailedComment) -> Unit,
    private val onClickCommentUser: (DetailedComment) -> Unit,
    private val context: Context,
    private val lifecycleOwner: LifecycleOwner
): RecyclerView.Adapter<PostCommentsAdapter.PostCommentViewHolder>() {

    private val expandedById = mutableMapOf<Long, Boolean>()

    private fun ensureExpander(tv: TextView): TextExpander {
        (tv.getTag(R.id.tag_text_expander) as? TextExpander)?.let { return it }
        return TextExpander(tv).also { tv.setTag(R.id.tag_text_expander, it) }
    }
    inner class PostCommentViewHolder(view: View): RecyclerView.ViewHolder(view) {
        val commentText = view.findViewById<TextView>(R.id.commentText)
        val commentUserPhoto = view.findViewById<ShapeableImageView>(R.id.commentUserPhoto)
        val commentUsername = view.findViewById<TextView>(R.id.commentUsername)
        val commentTimestamp = view.findViewById<TextView>(R.id.commentTimestamp)
        val commentSetCoolState = view.findViewById<MaterialButton>(R.id.commentSetCoolState)
        val commentSetReply = view.findViewById<MaterialButton>(R.id.commentSetReply)
        val commentUserLayout = view.findViewById<LinearLayout>(R.id.commentUserLayout)
    }

    init {
        setHasStableIds(true)
    }

    override fun getItemId(position: Int): Long {
        return comments[position].comment.id.hashCode().toLong()
    }

    override fun getItemCount(): Int = comments.size

    fun updateData(newComments: List<DetailedComment>) {
        val diffResult = DiffUtil.calculateDiff(object: DiffUtil.Callback() {
            override fun getOldListSize(): Int = comments.size
            override fun getNewListSize(): Int = newComments.size

            override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean =
                comments[oldItemPosition].comment.id == newComments[newItemPosition].comment.id

            override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean =
                comments[oldItemPosition] == newComments[newItemPosition]
        })
        comments = newComments
        diffResult.dispatchUpdatesTo(this)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostCommentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.dialog_post_recycler_comment_item, parent, false)

        Log.d("STACKYAPP", "Comments::onCreateViewHolder")

        return PostCommentViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: PostCommentViewHolder, position: Int) {
        val postComment = comments[position]
        val itemId = getItemId(position)

        // --- tus asignaciones actuales ---
        // TODO
        holder.commentUsername.text = "#" + postComment.author.userName
        holder.commentText.text = postComment.comment.body  // 1) el texto VA PRIMERO

        reactableStateInit(
            context,
            lifecycleOwner,
            itemId = postComment.comment.id,
            itemType = ParentType.COMMENT,
            reactableButton = holder.commentSetCoolState,
            entityDataInitial = postComment.reactions,
            // TODO
        )

        holder.commentSetReply.text = "replies (${postComment.repliesCount.toAbbrev()}) >"
        holder.commentTimestamp.text = timestampToText(postComment.comment.createdAt)

        // 👇 Colapso optimista para el primer frame
        holder.commentText.maxLines = 5
        holder.commentText.ellipsize = TextUtils.TruncateAt.END

        val loaderUserPhoto = CircularProgressDrawable(holder.itemView.context).apply {
            strokeWidth = 6f
            centerRadius = 32f
            setColorSchemeColors(ContextCompat.getColor(holder.itemView.context, R.color.white2))
            start()
        }
        // TODO
        holder.commentUserPhoto.loadImageInto(
            url = postComment.author.avatarUrl,
            placeholderDrawable = loaderUserPhoto,
        )
        // ----------------------------------

        // 2) Asegurar 1 expander por TextView (idempotente)
        val expander = ensureExpander(holder.commentText)

        // 3) Restaurar estado expandido (si existe)
        expander.setOpened(expandedById[itemId] == true)

        // 4) Toggle + persistir estado en el map
        holder.commentText.setOnClickListener {
            expander.toggle()
            expandedById[itemId] = expander.isTextOpened()
        }

        // Tus otros clicks siguen igual
        holder.commentSetReply.setOnClickListener { onClickReplies(postComment) }
        holder.commentUserLayout.setOnClickListener { onClickCommentUser(postComment) }
        holder.commentUserPhoto.setOnClickListener { onClickCommentUser(postComment) }
    }


}