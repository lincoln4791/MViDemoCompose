package com.example.mvidemocompose.itemlist

sealed class PostIntent {
    object FetchPosts : PostIntent()
}