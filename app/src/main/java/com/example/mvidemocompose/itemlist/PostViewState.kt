package com.example.mvidemocompose.itemlist

sealed class PostViewState {
    object Loading : PostViewState()
    data class Success(val posts: List<Post>) : PostViewState()
    data class Error(val message: String) : PostViewState()
}

