package com.example.mvidemocompose.itemlist

sealed class PostIntent {
    object FetchPosts : PostIntent()
    data class SelectPost(val postId: Int) : PostIntent()
}
