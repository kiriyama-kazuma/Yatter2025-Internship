package com.dmm.bootcamp.yatter2025.ui.userlist

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dmm.bootcamp.yatter2025.ui.LocalNavController
import org.koin.androidx.compose.getViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun UserListPage(
    listType: UserListType,
    targetUsername: String,
    userListViewModel: UserListViewModel = getViewModel { parametersOf(listType, targetUsername) }
) {
    val uiState by userListViewModel.uiState.collectAsStateWithLifecycle()
    val destination by userListViewModel.destination.collectAsStateWithLifecycle()
    val navController = LocalNavController.current
    
    LaunchedEffect(destination) {
        destination?.let {
            it.navigate(navController)
            userListViewModel.onCompleteNavigation()
        }
    }
    
    LifecycleEventEffect(event = Lifecycle.Event.ON_CREATE) {
        userListViewModel.onCreate()
    }
    
    UserListTemplate(
        userList = uiState.userList,
        isLoading = uiState.isLoading,
        isRefreshing = uiState.isRefreshing,
        isError = uiState.isError,
        listType = uiState.listType,
        targetUsername = uiState.targetUsername,
        onClickBack = { navController.popBackStack() },
        onRefresh = userListViewModel::onRefresh,
        onClickUser = userListViewModel::onClickUser,
    )
}