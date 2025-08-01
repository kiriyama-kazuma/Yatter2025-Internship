package com.dmm.bootcamp.yatter2025.ui.profile

import com.dmm.bootcamp.yatter2025.ui.profile.bindingmodel.ProfileBindingModel
import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.YweetBindingModel

data class ProfileUiState(
    val profile: ProfileBindingModel?,
    val yweetList: List<YweetBindingModel>,
    val isLoading: Boolean,
    val isRefreshing: Boolean,
    val isError: Boolean,
    val isMyProfile: Boolean,
    val isFollowing: Boolean,
    val isFollowActionLoading: Boolean,
) {
    companion object {
        fun empty(): ProfileUiState = ProfileUiState(
            profile = null,
            yweetList = emptyList(),
            isLoading = false,
            isRefreshing = false,
            isError = false,
            isMyProfile = true,
            isFollowing = false,
            isFollowActionLoading = false,
        )
    }
}