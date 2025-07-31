package com.dmm.bootcamp.yatter2025.ui.editprofile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dmm.bootcamp.yatter2025.ui.LocalNavController
import org.koin.androidx.compose.getViewModel

@Composable
fun EditProfilePage(
    editProfileViewModel: EditProfileViewModel = getViewModel(),
) {
    val uiState by editProfileViewModel.uiState.collectAsStateWithLifecycle()
    val destination by editProfileViewModel.destination.collectAsStateWithLifecycle()
    val navController = LocalNavController.current
    
    LaunchedEffect(destination) {
        destination?.let {
            it.navigate(navController)
            editProfileViewModel.onCompleteNavigation()
        }
    }
    
    LifecycleEventEffect(event = Lifecycle.Event.ON_CREATE) {
        editProfileViewModel.onCreate()
    }
    
    EditProfileTemplate(
        editProfileBindingModel = uiState.editProfileBindingModel,
        selectedAvatarUri = uiState.selectedAvatarUri,
        selectedHeaderUri = uiState.selectedHeaderUri,
        isLoading = uiState.isLoading,
        isUpdateEnabled = uiState.isUpdateEnabled,
        onChangedDisplayName = editProfileViewModel::onChangedDisplayName,
        onChangedNote = editProfileViewModel::onChangedNote,
        onAvatarSelected = editProfileViewModel::onAvatarSelected,
        onHeaderSelected = editProfileViewModel::onHeaderSelected,
        onClickUpdate = editProfileViewModel::onClickUpdate,
        onClickCancel = editProfileViewModel::onClickCancel,
    )
}