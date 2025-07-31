package com.dmm.bootcamp.yatter2025.ui.timelinetab

enum class TabType {
    HOME,
    PUBLIC
}

data class TimelineTabUiState(
    val selectedTab: TabType,
) {
    companion object {
        fun empty(): TimelineTabUiState = TimelineTabUiState(
            selectedTab = TabType.HOME,
        )
    }
}