package com.dmm.bootcamp.yatter2025.ui.profile

import com.dmm.bootcamp.yatter2025.ui.profile.bindingmodel.ProfileBindingModel

data class ProfileUiState(
    val profile: ProfileBindingModel?,
    val isLoading: Boolean,
    val isError: Boolean,
) {
    companion object {
        fun empty(): ProfileUiState = ProfileUiState(
            profile = null,
            isLoading = false,
            isError = false,
        )
    }
}