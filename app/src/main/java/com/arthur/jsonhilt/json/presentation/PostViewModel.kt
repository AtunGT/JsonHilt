package com.arthur.jsonhilt.presentation.post

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.arthur.jsonhilt.domain.model.Post
import com.arthur.jsonhilt.domain.usecase.GetPostsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PostState(
    val isLoading: Boolean = false,
    val posts: List<Post> = emptyList(),
    val error: String? = null
)

@HiltViewModel
class PostViewModel @Inject constructor(
    private val getPostsUseCase: GetPostsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PostState())
    val state: StateFlow<PostState> = _state

    init {
        loadPosts()
    }

    private fun loadPosts() {
        viewModelScope.launch {
            _state.value = PostState(isLoading = true)
            try {
                val posts = getPostsUseCase()
                _state.value = PostState(posts = posts)
            } catch (e: Exception) {
                _state.value = PostState(error = e.message)
            }
        }
    }
}
