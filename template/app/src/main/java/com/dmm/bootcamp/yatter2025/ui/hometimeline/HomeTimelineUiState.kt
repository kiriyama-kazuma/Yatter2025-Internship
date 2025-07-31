package com.dmm.bootcamp.yatter2025.ui.hometimeline

import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.YweetBindingModel

data class HomeTimelineUiState(
    val yweetList: List<YweetBindingModel>,
    val isLoading: Boolean,
    val isRefreshing: Boolean,
) {
    companion object {
        fun empty(): HomeTimelineUiState = HomeTimelineUiState(
            yweetList = emptyList(),
            isLoading = false,
            isRefreshing = false,
        )
    }
} 