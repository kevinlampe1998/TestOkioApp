package org.example.project

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.example.project.data.PostSDK
import org.example.project.domain.Post
import org.example.project.domain.RequestState

typealias CachedPosts = MutableState<RequestState<List<Post>>>

class MainViewModel(
    private val sdk: PostSDK
) : ViewModel() {
    var allPosts: CachedPosts = mutableStateOf(RequestState.Idle)
        private set

    init {
        viewModelScope.launch {
            allPosts.value = sdk.getAllPosts()
        }
    }
}