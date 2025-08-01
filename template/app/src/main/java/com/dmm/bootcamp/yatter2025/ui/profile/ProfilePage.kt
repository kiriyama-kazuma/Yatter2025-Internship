package com.dmm.bootcamp.yatter2025.ui.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dmm.bootcamp.yatter2025.ui.LocalNavController
import org.koin.androidx.compose.getViewModel

@Composable
fun ProfilePage(
    username: String? = null,
    profileViewModel: ProfileViewModel = getViewModel(),
) {
    val uiState by profileViewModel.uiState.collectAsStateWithLifecycle()
    val destination by profileViewModel.destination.collectAsStateWithLifecycle()
    val navController = LocalNavController.current
    
    LaunchedEffect(destination) {
        destination?.let {
            it.navigate(navController)
            profileViewModel.onCompleteNavigation()
        }
    }
    
    LifecycleEventEffect(event = Lifecycle.Event.ON_CREATE) {
        profileViewModel.onCreate(username)
    }
    
    ProfileTemplate(
        profile = uiState.profile,
        yweetList = uiState.yweetList,
        isLoading = uiState.isLoading,
        isRefreshing = uiState.isRefreshing,
        isError = uiState.isError,
        isMyProfile = uiState.isMyProfile,
        isFollowing = uiState.isFollowing,
        isFollowActionLoading = uiState.isFollowActionLoading,
        onClickBack = { navController.popBackStack() },
        onRefresh = profileViewModel::onRefresh,
        onClickYweet = profileViewModel::onClickYweet,
        onClickEdit = profileViewModel::onClickEdit,
        onClickFollow = profileViewModel::onClickFollow,
        onClickUnfollow = profileViewModel::onClickUnfollow,
        onClickFollowing = profileViewModel::onClickFollowing,
        onClickFollowers = profileViewModel::onClickFollowers,
    )
}