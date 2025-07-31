package com.dmm.bootcamp.yatter2025.ui.timelinetab

import androidx.lifecycle.ViewModel
import com.dmm.bootcamp.yatter2025.common.navigation.Destination
import com.dmm.bootcamp.yatter2025.ui.hometimeline.HomeTimelineViewModel
import com.dmm.bootcamp.yatter2025.ui.publictimeline.PublicTimelineViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TimelineTabViewModel(
    val homeTimelineViewModel: HomeTimelineViewModel,
    val publicTimelineViewModel: PublicTimelineViewModel,
) : ViewModel() {
    
    private val _uiState: MutableStateFlow<TimelineTabUiState> = MutableStateFlow(TimelineTabUiState.empty())
    val uiState: StateFlow<TimelineTabUiState> = _uiState.asStateFlow()
    
    // destination is handled by getCurrentDestination() method
    
    fun onCreate() {
        // 初回表示時に現在選択されているタブのデータを読み込む
        when (_uiState.value.selectedTab) {
            TabType.HOME -> homeTimelineViewModel.onResume()
            TabType.PUBLIC -> publicTimelineViewModel.onResume()
        }
    }
    
    fun onTabSelected(tabType: TabType) {
        _uiState.update { it.copy(selectedTab = tabType) }
        // タブ切り替え時に新しく選択されたタブのデータを読み込む
        when (tabType) {
            TabType.HOME -> homeTimelineViewModel.onResume()
            TabType.PUBLIC -> publicTimelineViewModel.onResume()
        }
    }
    
    fun onCompleteNavigation() {
        when (_uiState.value.selectedTab) {
            TabType.HOME -> homeTimelineViewModel.onCompleteNavigation()
            TabType.PUBLIC -> publicTimelineViewModel.onCompleteNavigation()
        }
    }
    
    fun getCurrentDestination(): StateFlow<Destination?> {
        return when (_uiState.value.selectedTab) {
            TabType.HOME -> homeTimelineViewModel.destination
            TabType.PUBLIC -> publicTimelineViewModel.destination
        }
    }
}