package com.dmm.bootcamp.yatter2025.ui.userlist

import com.dmm.bootcamp.yatter2025.ui.userlist.bindingmodel.UserListBindingModel

data class UserListUiState(
    val userList: List<UserListBindingModel>,
    val isLoading: Boolean,
    val isRefreshing: Boolean,
    val isError: Boolean,
    val listType: UserListType,
    val targetUsername: String,
) {
    companion object {
        fun empty(listType: UserListType, targetUsername: String): UserListUiState = UserListUiState(
            userList = emptyList(),
            isLoading = false,
            isRefreshing = false,
            isError = false,
            listType = listType,
            targetUsername = targetUsername,
        )
    }
}

enum class UserListType {
    FOLLOWING,
    FOLLOWERS
}