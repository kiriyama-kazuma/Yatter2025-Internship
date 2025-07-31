package com.dmm.bootcamp.yatter2025.ui.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dmm.bootcamp.yatter2025.ui.LocalNavController
import org.koin.androidx.compose.getViewModel

@Composable
fun ProfilePage(
    profileViewModel: ProfileViewModel = getViewModel(),
) {
    val uiState by profileViewModel.uiState.collectAsStateWithLifecycle()
    val navController = LocalNavController.current
    
    LifecycleEventEffect(event = Lifecycle.Event.ON_CREATE) {
        profileViewModel.onCreate()
    }
    
    ProfileTemplate(
        profile = uiState.profile,
        isLoading = uiState.isLoading,
        isError = uiState.isError,
        onClickBack = { navController.popBackStack() },
        onRefresh = profileViewModel::onRefresh,
    )
}