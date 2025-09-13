package com.example.mvidemocompose.itemlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {

    private val _state = MutableStateFlow<PostViewState>(PostViewState.Loading)
    val state: StateFlow<PostViewState> = _state.asStateFlow()

    fun handleIntent(intent: PostIntent) {
        when (intent) {
            is PostIntent.FetchPosts -> fetchPosts()
        }
    }

    private fun fetchPosts() {
        viewModelScope.launch {
            _state.value = PostViewState.Loading
            try {
                val posts = ApiClient.apiService.getPosts()
                _state.value = PostViewState.Success(posts)
            } catch (e: Exception) {
                _state.value = PostViewState.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }
}
