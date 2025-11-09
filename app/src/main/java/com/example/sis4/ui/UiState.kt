package com.example.sis4.ui

import com.example.sis4.data.Post

sealed interface UiState {
    data object Loading : UiState
    data class Error(val message: String) : UiState
    data class Content(val posts: List<Post>) : UiState
}
