package com.lyra.stacky

import android.annotation.SuppressLint
import android.app.ActivityOptions
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.annotation.OptIn
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.util.UnstableApi
import androidx.media3.ui.PlayerView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView
import com.lyra.stacky.extension.onLineCountReady
import com.lyra.stacky.extension.updateLayoutParams
import com.lyra.stacky.postCommentsComponent.PostCommentsAdapter
import com.lyra.stacky.postDetailComponent.PostMediaAdapter
import com.lyra.stacky.testData.AuthorEntity
import com.lyra.stacky.testData.DetailedComment
import com.lyra.stacky.testData.DetailedFeedItem
import com.lyra.stacky.testData.DetailedFeedReaction
import com.lyra.stacky.testData.MediaEntity
import com.lyra.stacky.testData.PostEntity
import com.lyra.stacky.testData.FakeAPI
import com.lyra.stacky.testData.ParentType
import com.lyra.stacky.util.BottomDraggableDialog
import com.lyra.stacky.util.PlayerSurfaceBridge
import com.lyra.stacky.util.RecyclerSpacingItemDecoration
import com.lyra.stacky.util.VideoPlayerPool
import com.lyra.stacky.util.logd
import com.lyra.stacky.util.reactableStateInit
import com.lyra.stacky.util.timestampToText
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.lang.ref.WeakReference


const val userId = "1"

data class User (
    val id: String,
)

class PostDetailActivity: BaseActivity(R.layout.activity_post_detail, true) {

    private lateinit var post: PostEntity

    // TODO: Aplicar el tipo correcto de dato para user
    private lateinit var author: AuthorEntity
    private lateinit var media: List<MediaEntity>

    private lateinit var comments: List<DetailedComment>

    private lateinit var reactions: DetailedFeedReaction

    private var isCaptionExpanded = false

    private lateinit var postTextLayout: LinearLayout

    private lateinit var postCaptionContainer: LinearLayout
    private lateinit var captionText: TextView
    private lateinit var usernameText: TextView
    private lateinit var timestampText: TextView
    private lateinit var userPhoto: ShapeableImageView
    private lateinit var captionScroll: ScrollView

    private lateinit var recyclerPostMedia: RecyclerView
    private var postMediaAdapter: PostMediaAdapter? = null

    private lateinit var setCoolButton: Button
    private lateinit var openCommentsButton: Button

    private lateinit var commentsDialog: BottomDraggableDialog

    private val maxLinesDefault = 5
    private val ellipsizeDefault = TextUtils.TruncateAt.END


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        captionText = findViewById(R.id.postCaption)
        captionScroll = findViewById(R.id.captionScroll)
        usernameText = findViewById(R.id.postUsername)
        timestampText = findViewById(R.id.postTimestamp)
        userPhoto = findViewById(R.id.postUserPhoto)
        recyclerPostMedia = findViewById(R.id.recyclerPostMedia)
        postTextLayout = findViewById(R.id.postTextLayout)
        postCaptionContainer = findViewById(R.id.postCaptionContainer)

        openCommentsButton = findViewById(R.id.postOpenCommentsButton)
        setCoolButton = findViewById(R.id.postSetCoolButtom)

        initJson()
    }

    private fun initJson() {
        val postId = intent.getStringExtra("POST_ID")

        if (postId == null) {
            Toast
                .makeText(this, "An error ocurred while showing the post details", Toast.LENGTH_SHORT)
                .show()
            return finish()
        }

         // TODO
        lifecycleScope.launch {
            val feedDetail = withContext(Dispatchers.IO) {
                FakeAPI.getFeedDetailById(postId)
            }

            if (feedDetail == null) {
                Toast
                    .makeText(this@PostDetailActivity, "An error ocurred while showing the post details", Toast.LENGTH_SHORT)
                    .show()
                finish()
                return@launch
            }

            onBackPressedDispatcher.addCallback(this@PostDetailActivity, object: OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {

                    Log.d("STACKYAPP", "isCommentsExpanded: ${commentsDialog.isBeingShown()}")
                    Log.d("STACKYAPP", "isCaptionExpanded: $isCaptionExpanded")

                    when {
                        commentsDialog.isBeingShown() -> commentsDialog.hide()
                        isCaptionExpanded -> animateCaptionSwap {
                            isCaptionExpanded = false
                            captionText.maxLines = maxLinesDefault
                            captionText.ellipsize = ellipsizeDefault
                            captionScroll.post { captionScroll.fullScroll(View.FOCUS_UP) }
                        }
                        else -> {
                            isEnabled = false
                            onBackPressedDispatcher.onBackPressed()
                        }
                    }
                }
            })

            post = feedDetail.post
            author = feedDetail.author
            media = feedDetail.media
            comments = feedDetail.comments
            reactions = feedDetail.reactions

            initDetails()
            initCaptionExpander()
            initMedia()
            initComments()
        }
    }

    @SuppressLint("SetTextI18n")
    private fun initDetails() {
        captionText.text = post.body
        usernameText.text = "#" + author.userName
        timestampText.text = "posted ${timestampToText(post.createdAt)}"
    }

    private fun initCaptionExpander() {
        // Config default
        var canExpand = true

        if (media.isEmpty()) {
            isCaptionExpanded = true
            captionText.maxLines = Int.MAX_VALUE
            captionText.ellipsize = null
            return
        }

        captionText.onLineCountReady { count ->
            if (count <= maxLinesDefault) {
                canExpand = false
                isCaptionExpanded = false
            }
            captionText.maxLines = maxLinesDefault
            captionText.ellipsize = ellipsizeDefault
        }

        captionText.setOnClickListener {
            if (!canExpand) return@setOnClickListener

            animateCaptionSwap {
                isCaptionExpanded = !isCaptionExpanded
                captionText.maxLines = if (isCaptionExpanded) Int.MAX_VALUE else maxLinesDefault
                captionText.ellipsize = if (isCaptionExpanded) null else ellipsizeDefault
                if (isCaptionExpanded) captionScroll.post { captionScroll.fullScroll(View.FOCUS_UP) }
            }
        }
    }


    private fun animateCaptionSwap(block: () -> Unit) {
        captionText.animate().alpha(0f).setDuration(120).withEndAction {
            block()
            captionText.animate().alpha(1f).setDuration(120).start()
        }.start()
    }


    @SuppressLint("SetTextI18n")
    private fun renderPostHeader(feed: DetailedFeedItem) {
        captionText.text = feed.post.body
        usernameText.text = "#${feed.author.userName}"
        timestampText.text = "posted ${timestampToText(feed.post.createdAt)}"
    }

    @OptIn(UnstableApi::class)
    fun initMedia() {
        recyclerPostMedia.clearOnScrollListeners()

        recyclerPostMedia.adapter = null
        recyclerPostMedia.layoutManager = null
        recyclerPostMedia.itemAnimator = null // opcional, por si se buguea
        recyclerPostMedia.removeAllViews() // quita vistas infladas anteriores

        setCoolButton.setOnClickListener(null)
        openCommentsButton.setOnClickListener(null)


        val mainContainer = findViewById<LinearLayout>(R.id.mainContainer)

        reactableStateInit(
            this,
            this,
            post.id,
            ParentType.POST,
            setCoolButton,
            reactions,
            onAfterReaction = { updatedReaction ->
                logd("ON AFTER REACTION")
                logd(updatedReaction.toString())
                this.reactions = updatedReaction


                val refreshed = FakeAPI.getFeedDetailById(post.id) ?: return@reactableStateInit

                this.media = refreshed.media
                this.comments = refreshed.comments
                this.reactions = refreshed.reactions

                logd(this.reactions.toString())


                renderPostHeader(refreshed)
                postMediaAdapter?.updateData(media)

                if (::commentsDialog.isInitialized && commentsDialog.isBeingShown()) {
                    val recycler = findViewById<RecyclerView>(R.id.recyclerPostComments)
                    (recycler.adapter as? PostCommentsAdapter)?.updateData(comments)
                }
            }
        )

        if (media.isNotEmpty()) {
            mainContainer.layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT
            postCaptionContainer.layoutParams.height = ViewGroup.LayoutParams.WRAP_CONTENT
            recyclerPostMedia.visibility = View.VISIBLE
            postCaptionContainer.gravity = Gravity.START
            captionText.gravity = Gravity.START or Gravity.TOP

            val options = ActivityOptions.makeCustomAnimation(
                this@PostDetailActivity,
                R.anim.slide_in_bottom,
                R.anim.fade_out_fast,
            )

            postMediaAdapter = PostMediaAdapter(
                media = media.toMutableList(),
                recyclerView = recyclerPostMedia,
                providePlayer = { ctx -> VideoPlayerPool.get(ctx, targetBufferMB = 20) },
                onClickImage = { item ->
                    startActivity(Intent(this, PostImageViewerActivity::class.java).apply {
                        putExtra("MEDIA_URL", item.url)
                    }, options.toBundle())
                },
                onClickVideo = { holder, item, videoSeekPosition ->
                    val player = VideoPlayerPool.get(this)

                    PlayerSurfaceBridge.lastHolder = WeakReference(holder.playerView)
                    PlayerView.switchTargetView(player, holder.playerView, null)

                    startActivity(Intent(this, PostVideoViewerActivity::class.java).apply {
                        putExtra("MEDIA_URL", item.url)
                        putExtra("VIDEO_SEEK_POSITION", videoSeekPosition)
                    }, options.toBundle())
                })

            val spanCount = if (media.size < 4) 1 else 2
            recyclerPostMedia.layoutManager = GridLayoutManager(this@PostDetailActivity, spanCount)
            recyclerPostMedia.adapter = postMediaAdapter
            postMediaAdapter!!.updateData(media)

            val spacing = resources.getDimensionPixelSize(R.dimen.spacing_10dp)

            // 🔹 Limpia decoraciones anteriores
            while (recyclerPostMedia.itemDecorationCount > 0) {
                recyclerPostMedia.removeItemDecorationAt(0)
            }

            // ✅ Usa la versión auto-adaptable del decorator (sin spanCount manual)
            recyclerPostMedia.addItemDecoration(RecyclerSpacingItemDecoration(spacing))

            recyclerPostMedia.clipToPadding = false

            recyclerPostMedia.post {
                val bottomLayout = findViewById<View>(R.id.bottomLayout)   // usa el id real
                val textLayout   = findViewById<View>(R.id.postTextLayout)

                val extraBottomPadding = (bottomLayout?.height ?: 0) + (textLayout?.height ?: 0)

                // aplica padding una sola vez y listo
                recyclerPostMedia.setPadding(
                    recyclerPostMedia.paddingLeft,
                    recyclerPostMedia.paddingTop,
                    recyclerPostMedia.paddingRight,
                    extraBottomPadding
                )
            }

        } else {
            recyclerPostMedia.visibility = View.GONE
            captionText.maxLines = Int.MAX_VALUE
            captionText.ellipsize = null

            captionText.onLineCountReady { count ->
                Log.d("STACKYAPP--", "Conteo de lineas visibles en la UI -> $count")
                isCaptionExpanded = false
                if (count <= 8) {
                    postCaptionContainer.post {
                        captionText.gravity = Gravity.CENTER

                        mainContainer.layoutParams = mainContainer.layoutParams.apply {
                            height = ViewGroup.LayoutParams.MATCH_PARENT
                        }

                        postCaptionContainer.updateLayoutParams<FrameLayout.LayoutParams> {
                            gravity = Gravity.CENTER
                            height = FrameLayout.LayoutParams.WRAP_CONTENT
                        }
                    }
                }
            }
        }
    }

    private fun initComments() {

        Log.d("STACKYAPP", "Comentarios: $comments")

        val root = findViewById<FrameLayout>(android.R.id.content)
        commentsDialog = BottomDraggableDialog(
            context = this@PostDetailActivity,
            layoutInflater = layoutInflater,
            rootView = root,
            layoutId = R.layout.dialog_post_comments,

            onUntilReady = { dialogPanel ->
                val content = dialogPanel.findViewById<FrameLayout>(R.id.dialogMain)

                // ⚙️ Crear loader y guardarlo como tag temporal
                val loader = ProgressBar(this@PostDetailActivity).apply {
                    isIndeterminate = true
                    id = View.generateViewId()
                }

                content.addView(
                    loader,
                    FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        Gravity.CENTER
                    )
                )

                // Guardamos una referencia directa al loader dentro del content
                content.setTag(R.id.dialog_loader, loader)
            },

            onReady = { dialogPanel ->
                val content = dialogPanel.findViewById<FrameLayout>(R.id.dialogMain)

                // 🔹 Intentar recuperar el loader por tag
                val loader = content.getTag(R.id.dialog_loader) as? ProgressBar
                loader?.let { content.removeView(it) } // 💥 adiós loader

                // Ahora sí, agregar el contenido real
                val recyclerComments = findViewById<RecyclerView>(R.id.recyclerPostComments)
                (recyclerComments.parent as? ViewGroup)?.removeView(recyclerComments)
                content.addView(recyclerComments)

                recyclerComments.layoutManager = LinearLayoutManager(this@PostDetailActivity)
                recyclerComments.adapter = PostCommentsAdapter(
                    // TODO
                    // comments = comments,
                    comments = comments,
                    recyclerView = recyclerComments,
                    onClickReplies = {
                        Toast.makeText(this, "Clicked replies", Toast.LENGTH_SHORT).show()
                    },
                    onClickSetCool = {
                        Toast.makeText(this, "Clicked cool", Toast.LENGTH_SHORT).show()
                    },
                    onClickCommentUser = {
                        Toast.makeText(
                            this,
                            "Clicked post user",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    context = this@PostDetailActivity,
                    lifecycleOwner = this@PostDetailActivity
                )
            }
        )


        openCommentsButton.setOnClickListener {
            commentsDialog.toggle()
            Log.d("STACKYAPP", "FLAG is now -> ${commentsDialog.isBeingShown()}")
        }


    }

    @OptIn(UnstableApi::class)
    override fun onResume() {
        super.onResume()
        val player = VideoPlayerPool.get(this)
        player.volume = 0f
        val pv = PlayerSurfaceBridge.lastHolder?.get()
        if (pv != null) {
            PlayerView.switchTargetView(player, null, pv)
        } else {
            postMediaAdapter?.rebindToBestVisible()
        }
    }

    override fun finish() {
        super.finish()
        overridePendingTransition(R.anim.fade_in_fast, R.anim.slide_out_bottom)
    }

    override fun onDestroy() {
        commentsDialog.dispose()
        super.onDestroy()
    }
}
