package com.dmm.bootcamp.yatter2025.ui.userlist.bindingmodel

data class UserListBindingModel(
    val id: String,
    val username: String,
    val displayName: String?,
    val note: String?,
    val avatar: String?,
    val followingCount: Int,
    val followerCount: Int,
)