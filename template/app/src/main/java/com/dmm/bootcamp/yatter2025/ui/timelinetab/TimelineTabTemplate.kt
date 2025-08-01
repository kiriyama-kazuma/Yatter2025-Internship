package com.dmm.bootcamp.yatter2025.ui.timelinetab

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Surface
import androidx.compose.material.Tab
import androidx.compose.material.TabRow
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.dmm.bootcamp.yatter2025.ui.hometimeline.HomeTimelineTemplate
import com.dmm.bootcamp.yatter2025.ui.hometimeline.HomeTimelineUiState
import com.dmm.bootcamp.yatter2025.ui.publictimeline.PublicTimelineTemplate
import com.dmm.bootcamp.yatter2025.ui.publictimeline.PublicTimelineUiState
import com.dmm.bootcamp.yatter2025.ui.theme.Yatter2025Theme

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun TimelineTabTemplate(
    selectedTab: TabType,
    onTabSelected: (TabType) -> Unit,
    homeTimelineUiState: HomeTimelineUiState,
    publicTimelineUiState: PublicTimelineUiState,
    onHomeRefresh: () -> Unit,
    onPublicRefresh: () -> Unit,
    onClickPost: () -> Unit,
    onClickYweet: (String) -> Unit,
    onClickUser: (String) -> Unit,
    onClickProfile: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // トップバー
        TopAppBar(
            title = { Text("Yatter") },
            actions = {
                IconButton(onClick = onClickProfile) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "プロフィール"
                    )
                }
            }
        )
        
        // タブロウ
        TabRow(
            selectedTabIndex = when (selectedTab) {
                TabType.HOME -> 0
                TabType.PUBLIC -> 1
            }
        ) {
            Tab(
                selected = selectedTab == TabType.HOME,
                onClick = { onTabSelected(TabType.HOME) },
                text = { Text("ホーム") }
            )
            Tab(
                selected = selectedTab == TabType.PUBLIC,
                onClick = { onTabSelected(TabType.PUBLIC) },
                text = { Text("パブリック") }
            )
        }
        
        // タブコンテンツ
        when (selectedTab) {
            TabType.HOME -> {
                                    HomeTimelineTemplate(
                        yweetList = homeTimelineUiState.yweetList,
                        isLoading = homeTimelineUiState.isLoading,
                        isRefreshing = homeTimelineUiState.isRefreshing,
                        onRefresh = onHomeRefresh,
                        onClickPost = onClickPost,
                        onClickYweet = onClickYweet,
                        onClickUser = onClickUser,
                    )
            }
            TabType.PUBLIC -> {
                                    PublicTimelineTemplate(
                        yweetList = publicTimelineUiState.yweetList,
                        isLoading = publicTimelineUiState.isLoading,
                        isRefreshing = publicTimelineUiState.isRefreshing,
                        onRefresh = onPublicRefresh,
                        onClickPost = onClickPost,
                        onClickYweet = onClickYweet,
                        onClickUser = onClickUser,
                    )
            }
        }
    }
}

@Preview
@Composable
private fun TimelineTabTemplatePreview() {
    Yatter2025Theme {
        Surface {
            TimelineTabTemplate(
                selectedTab = TabType.HOME,
                onTabSelected = {},
                homeTimelineUiState = HomeTimelineUiState.empty(),
                publicTimelineUiState = PublicTimelineUiState.empty(),
                onHomeRefresh = {},
                onPublicRefresh = {},
                onClickPost = {},
                onClickYweet = {},
                onClickProfile = {},
                onClickUser = {},
            )
        }
    }
}