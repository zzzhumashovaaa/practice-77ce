package com.example.practice7.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practice7.data.remote.PostDto
import com.example.practice7.data.repository.PostRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PostViewModel(
    private val repo: PostRepository
) : ViewModel() {

    private val _state = MutableStateFlow<UiState<List<PostDto>>>(UiState.Loading)
    val state: StateFlow<UiState<List<PostDto>>> = _state

    fun loadPosts() {
        _state.value = UiState.Loading
        viewModelScope.launch {
            val result = repo.fetchPosts()
            _state.value = result.fold(
                onSuccess = { UiState.Success(it) },
                onFailure = { UiState.Error(it.message ?: "Белгісіз қате") }
            )
        }
    }
}