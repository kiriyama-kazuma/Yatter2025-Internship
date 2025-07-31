package com.dmm.bootcamp.yatter2025.ui.yweetdetail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dmm.bootcamp.yatter2025.ui.LocalNavController
import org.koin.androidx.compose.getViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun YweetDetailPage(
    yweetId: String,
    yweetDetailViewModel: YweetDetailViewModel = getViewModel { parametersOf(yweetId) },
) {
    val uiState by yweetDetailViewModel.uiState.collectAsStateWithLifecycle()
    val navController = LocalNavController.current
    
    LifecycleEventEffect(event = Lifecycle.Event.ON_CREATE) {
        yweetDetailViewModel.onCreate()
    }
    
    YweetDetailTemplate(
        yweet = uiState.yweet,
        isLoading = uiState.isLoading,
        isError = uiState.isError,
        onClickBack = {
            navController.popBackStack()
        },
    )
} 