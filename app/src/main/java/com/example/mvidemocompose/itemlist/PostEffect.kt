package com.example.mvidemocompose.itemlist

sealed class PostEffect {
    data class ShowToast(val message: String) : PostEffect()
    data class NavigateToDetail(val postId: Int) : PostEffect()
}
