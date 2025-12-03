package com.lyra.stacky

import android.app.ActivityOptions
import android.content.Intent
import android.content.res.Resources
import android.os.Bundle
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.CircularProgressDrawable
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.imageview.ShapeableImageView
import com.lyra.stacky.extension.loadImageInto
import com.lyra.stacky.postsComponent.PostAdapter
import com.lyra.stacky.testData.FakeAPI
import com.lyra.stacky.testData.FastFeedItem
import com.lyra.stacky.util.RecyclerSpacingItemDecoration
import com.lyra.stacky.util.logd
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext

fun Float.dpToPx(): Float {
    return this * Resources.getSystem().displayMetrics.density
}

class PostsActivity: BaseActivity(R.layout.activity_posts, true) {

    private lateinit var swipeRefreshPosts: SwipeRefreshLayout
    private lateinit var recyclerPosts: RecyclerView
    private lateinit var postsAdapter: PostAdapter
    private lateinit var avatarImage: ShapeableImageView
    private val userPosts = mutableListOf<FastFeedItem>()
    private var currentPage = 0
    private val limitPerPage = 15
    private var isLoading = false
    private var hasMorePosts = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        initAvatar()
        initRecycler()
    }

    private fun initAvatar() {
        lifecycleScope.launch {
            try {
                val user = withContext(Dispatchers.IO) {
                    FakeAPI.Session.getUserSession()
                }

                avatarImage = findViewById(R.id.avatarImage)

                val loaderAvatar = CircularProgressDrawable(avatarImage.context).apply {
                    strokeWidth = 6f
                    centerRadius = 32f
                    setColorSchemeColors(ContextCompat.getColor(avatarImage.context, R.color.white2))
                    start()
                }

                avatarImage.loadImageInto(
                    url = user.avatarUrl,
                    placeholderDrawable = loaderAvatar,
                    centerInside = true
                )
            } catch (e: Exception) {
                logd("Error al cargar avatar", e)
            }
        }
    }

    private fun initRecycler() {
        recyclerPosts = findViewById(R.id.recyclerPosts)
        avatarImage = findViewById(R.id.avatarImage)

        recyclerPosts.apply {
            adapter = null
            layoutManager = null
            itemAnimator = null
            removeAllViews()
        }

        postsAdapter = PostAdapter(userPosts, recyclerPosts) { userPost ->
            val intent = Intent(this@PostsActivity, PostDetailActivity::class.java).apply {
                putExtra("POST_ID", userPost.post.id)
            }
            val options = ActivityOptions.makeCustomAnimation(
                this@PostsActivity,
                R.anim.slide_in_bottom,
                R.anim.fade_out_fast
            )
            startActivity(intent, options.toBundle())
        }

        val spanCount = 2
        recyclerPosts.layoutManager = GridLayoutManager(this@PostsActivity, spanCount)
        val spacing = resources.getDimensionPixelSize(R.dimen.spacing_10dp)
        recyclerPosts.addItemDecoration(RecyclerSpacingItemDecoration(spacing, spanCount))
        recyclerPosts.adapter = postsAdapter

        // inicializa listeners y la primera carga
        initScrollListener()
        swipeRefreshLayout()
        fetchPosts() // primera carga
    }

    private fun swipeRefreshLayout() {
        swipeRefreshPosts = findViewById(R.id.refreshPosts)
        swipeRefreshPosts.setColorSchemeResources(
            R.color.blue1,
            R.color.purple_200,
            R.color.teal_200
        )
        swipeRefreshPosts.setOnRefreshListener { refreshPosts() }
    }

    private fun initScrollListener() {
        recyclerPosts.clearOnScrollListeners() // ✅ Por si se vuelve a llamar

        recyclerPosts.addOnScrollListener(object: RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                if (dy <= 0) return // Nada de scroll up

                val layoutManager = recyclerView.layoutManager as GridLayoutManager
                val totalItems = layoutManager.itemCount
                val lastVisible = layoutManager.findLastVisibleItemPosition()

                // Solo carga si faltan y no esta cargando
                if (!isLoading && hasMorePosts && lastVisible >= totalItems - 4) {
                    fetchPosts()
                }
            }
        })
    }

    private fun fetchPosts() {
        lifecycleScope.launch {
            if (!hasMorePosts || isLoading) return@launch
            isLoading = true

            try {
                val newPosts = withContext(Dispatchers.IO) {
                    FakeAPI.getFastFeed(currentPage * limitPerPage, limitPerPage)
                }

                if (newPosts.isEmpty()) {
                    hasMorePosts = false
                    return@launch
                }

                val start = userPosts.size
                userPosts.addAll(newPosts)
                postsAdapter.notifyItemRangeInserted(start, newPosts.size)

                currentPage++
            } catch (e: Exception) {
                logd("Failed fetching feed", e)
            } finally {
                isLoading = false
            }
        }
    }


    private fun refreshPosts() {
        swipeRefreshPosts.isRefreshing = true

        lifecycleScope.launch {
            try {
                currentPage = 0
                hasMorePosts = true

                val newPosts = withContext(Dispatchers.IO) {
                    FakeAPI.getFastFeed(currentPage * limitPerPage, limitPerPage)
                }

                postsAdapter.updateData(newPosts)
                userPosts.clear()
                userPosts.addAll(newPosts)

                currentPage++
            } catch (e: Exception) {
                logd("Failed refreshing feed", e)
            } finally {
                swipeRefreshPosts.isRefreshing = false
            }
        }
    }
}
