package com.dmm.bootcamp.yatter2025.ui.publictimeline

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmm.bootcamp.yatter2025.common.navigation.Destination
import com.dmm.bootcamp.yatter2025.domain.repository.YweetRepository
import com.dmm.bootcamp.yatter2025.ui.post.PostDestination
import com.dmm.bootcamp.yatter2025.ui.profile.ProfileDestination
import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.converter.YweetConverter
import com.dmm.bootcamp.yatter2025.ui.yweetdetail.YweetDetailDestination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PublicTimelineViewModel(
    private val yweetRepository: YweetRepository,
): ViewModel() {
    private val _uiState: MutableStateFlow<PublicTimelineUiState> =
        MutableStateFlow(PublicTimelineUiState.empty())
    val uiState: StateFlow<PublicTimelineUiState> = _uiState.asStateFlow()

    private val _destination = MutableStateFlow<Destination?>(null)
    val destination: StateFlow<Destination?> = _destination.asStateFlow()

    fun onResume() {
        viewModelScope.launch { // 1
            _uiState.update { it.copy(isLoading = true) } // 2
            fetchPublicTimeline() // 3
            _uiState.update { it.copy(isLoading = false) } // 4
        }
    }

    fun onRefresh() {
        viewModelScope.launch { // 1
            _uiState.update { it.copy(isRefreshing = true) } // 2
            fetchPublicTimeline() // 3
            _uiState.update { it.copy(isRefreshing = false) } // 4
        }
    }

    fun onClickPost() {
        _destination.value = PostDestination()
    }

    fun onClickYweet(yweetId: String) {
        _destination.value = YweetDetailDestination(yweetId)
    }

    fun onClickUser(username: String) {
        _destination.value = ProfileDestination(username)
    }

    fun onCompleteNavigation() {
        _destination.value = null
    }

    private suspend fun fetchPublicTimeline() {
        val yweetList = yweetRepository.findAllPublic() // 1
        _uiState.update {
            it.copy(
                yweetList = YweetConverter.convertToBindingModel(yweetList), // 2
            )
        }
    }
}