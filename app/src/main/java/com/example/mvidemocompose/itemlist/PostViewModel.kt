package com.example.mvidemocompose.itemlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

open class PostViewModel : ViewModel() {

    private val _state = MutableStateFlow<PostViewState>(PostViewState.Loading)
    val state: StateFlow<PostViewState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<PostEffect>() // one-time events
    val effect: SharedFlow<PostEffect> = _effect.asSharedFlow()

    fun handleIntent(intent: PostIntent) {
        when (intent) {
            is PostIntent.FetchPosts -> fetchPosts()
            is PostIntent.SelectPost -> onPostSelected(intent.postId)
        }
    }

    private fun fetchPosts() {
        viewModelScope.launch {
            _state.value = PostViewState.Loading
            try {
                val posts = ApiClient.apiService.getPosts()
                _state.value = PostViewState.Success(posts)
            } catch (e: Exception) {
                _state.value = PostViewState.Error("Failed: ${e.localizedMessage}")
                _effect.emit(PostEffect.ShowToast("Something went wrong!"))
            }
        }
    }

    private fun onPostSelected(postId: Int) {
        viewModelScope.launch {
            _effect.emit(PostEffect.NavigateToDetail(postId))
        }
    }
}

