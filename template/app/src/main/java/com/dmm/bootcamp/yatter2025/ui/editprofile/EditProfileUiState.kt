package com.dmm.bootcamp.yatter2025.ui.editprofile

import android.net.Uri
import com.dmm.bootcamp.yatter2025.ui.editprofile.bindingmodel.EditProfileBindingModel

data class EditProfileUiState(
    val editProfileBindingModel: EditProfileBindingModel,
    val selectedAvatarUri: Uri?,
    val selectedHeaderUri: Uri?,
    val isLoading: Boolean,
    val isUpdateEnabled: Boolean,
) {
    companion object {
        fun empty(): EditProfileUiState = EditProfileUiState(
            editProfileBindingModel = EditProfileBindingModel(
                displayName = "",
                note = ""
            ),
            selectedAvatarUri = null,
            selectedHeaderUri = null,
            isLoading = false,
            isUpdateEnabled = false,
        )
    }
}