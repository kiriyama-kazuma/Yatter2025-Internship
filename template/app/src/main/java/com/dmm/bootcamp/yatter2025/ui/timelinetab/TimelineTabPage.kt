package com.dmm.bootcamp.yatter2025.ui.timelinetab

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dmm.bootcamp.yatter2025.ui.LocalNavController
import org.koin.androidx.compose.getViewModel

@Composable
fun TimelineTabPage(
    timelineTabViewModel: TimelineTabViewModel = getViewModel(),
) {
    val tabUiState by timelineTabViewModel.uiState.collectAsStateWithLifecycle()
    val homeUiState by timelineTabViewModel.homeTimelineViewModel.uiState.collectAsStateWithLifecycle()
    val publicUiState by timelineTabViewModel.publicTimelineViewModel.uiState.collectAsStateWithLifecycle()
    val timelineTabDestination by timelineTabViewModel.destination.collectAsStateWithLifecycle()
    val currentTabDestination by timelineTabViewModel.getCurrentDestination().collectAsStateWithLifecycle()
    val navController = LocalNavController.current
    
    // TimelineTabViewModel自体のナビゲーション（プロフィール画面など）
    LaunchedEffect(timelineTabDestination) {
        timelineTabDestination?.let {
            it.navigate(navController)
            timelineTabViewModel.onCompleteNavigation()
        }
    }
    
    // 各タブのナビゲーション（投稿画面、詳細画面など）
    LaunchedEffect(currentTabDestination) {
        currentTabDestination?.let {
            it.navigate(navController)
            when (tabUiState.selectedTab) {
                TabType.HOME -> timelineTabViewModel.homeTimelineViewModel.onCompleteNavigation()
                TabType.PUBLIC -> timelineTabViewModel.publicTimelineViewModel.onCompleteNavigation()
            }
        }
    }
    
    LaunchedEffect(tabUiState.selectedTab) {
        when (tabUiState.selectedTab) {
            TabType.HOME -> timelineTabViewModel.homeTimelineViewModel.onResume()
            TabType.PUBLIC -> timelineTabViewModel.publicTimelineViewModel.onResume()
        }
    }
    
    TimelineTabTemplate(
        selectedTab = tabUiState.selectedTab,
        onTabSelected = timelineTabViewModel::onTabSelected,
        homeTimelineUiState = homeUiState,
        publicTimelineUiState = publicUiState,
        onHomeRefresh = timelineTabViewModel.homeTimelineViewModel::onRefresh,
        onPublicRefresh = timelineTabViewModel.publicTimelineViewModel::onRefresh,
        onClickPost = when (tabUiState.selectedTab) {
            TabType.HOME -> timelineTabViewModel.homeTimelineViewModel::onClickPost
            TabType.PUBLIC -> timelineTabViewModel.publicTimelineViewModel::onClickPost
        },
        onClickYweet = when (tabUiState.selectedTab) {
            TabType.HOME -> timelineTabViewModel.homeTimelineViewModel::onClickYweet
            TabType.PUBLIC -> timelineTabViewModel.publicTimelineViewModel::onClickYweet
        },
        onClickUser = when (tabUiState.selectedTab) {
            TabType.HOME -> timelineTabViewModel.homeTimelineViewModel::onClickUser
            TabType.PUBLIC -> timelineTabViewModel.publicTimelineViewModel::onClickUser
        },
        onClickProfile = timelineTabViewModel::onClickProfile,
    )
}