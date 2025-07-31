package com.dmm.bootcamp.yatter2025.ui.editprofile

import com.dmm.bootcamp.yatter2025.ui.editprofile.bindingmodel.EditProfileBindingModel

data class EditProfileUiState(
    val editProfileBindingModel: EditProfileBindingModel,
    val isLoading: Boolean,
    val isUpdateEnabled: Boolean,
) {
    companion object {
        fun empty(): EditProfileUiState = EditProfileUiState(
            editProfileBindingModel = EditProfileBindingModel(
                displayName = "",
                note = ""
            ),
            isLoading = false,
            isUpdateEnabled = false,
        )
    }
}