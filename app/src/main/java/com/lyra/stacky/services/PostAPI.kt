package com.lyra.stacky.services

import com.lyra.stacky.getFakedUserPosts
import com.lyra.stacky.postsComponent.CoolState
import com.lyra.stacky.postsComponent.PostDetail
import com.lyra.stacky.postsComponent.UserPost
import com.lyra.stacky.setCool
import kotlinx.coroutines.delay

val imageUrlList = listOf(
    "https://images.unsplash.com/photo-1503023345310-bd7c1de61c7d",
    "https://images.unsplash.com/photo-1516117172878-fd2c41f4a759",
    "https://images.unsplash.com/photo-1498050108023-c5249f4df085",
    "https://images.unsplash.com/photo-1472214103451-9374bd1c798e",
    "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f",
    "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
    "https://images.unsplash.com/photo-1579546929518-9e396f3cc809",
    "https://images.unsplash.com/photo-1551218808-94e220e084d2",
    "https://images.unsplash.com/photo-1504384308090-c894fdcc538d",
    "https://images.unsplash.com/photo-1579167728798-a1cf3d595960",
    "https://images.unsplash.com/photo-1727095800610-448f8d5f8660",
    "https://images.unsplash.com/photo-1740508906540-70b8ce72c7b4",
    "https://images.unsplash.com/photo-1608889175123-8ee362201f81",
    "https://images.unsplash.com/photo-1661265117335-4f2bb4cd966e",
    "https://images.unsplash.com/photo-1661623358405-3f5c3f974a02"
)



object PostAPI {
    private val allPosts: List<UserPost> = getFakedUserPosts()

    fun getPosts(page: Int = 0, limit: Int = 20): List<UserPost> {
        val start = page * limit
        val end = minOf(start + limit, allPosts.size)
        return if (start < allPosts.size) allPosts.subList(start, end) else emptyList()
    }

    suspend fun getPostById(postId: String): PostDetail? {
        val userPost = allPosts.find { it.post.id == postId } ?: return null
        return getFakedPostDetailByPostId(userPost.post.id)
    }

    suspend fun getPostMediaByPostId(postId: String) = getFakedPostDetailByPostId(postId)

    suspend fun getFakedPostDetailByPostId(postId: String): PostDetail? {
        delay(100)
        return com.lyra.stacky.getFakedPostDetailByPostId(postId)
    }
    suspend fun setCoolState(userId: String, postId: String, state: CoolState): Boolean {
        delay(100)
        return setCool(userId, postId, state)
    }
}