package com.dmm.bootcamp.yatter2025.ui.userlist.bindingmodel.converter

import com.dmm.bootcamp.yatter2025.domain.model.User
import com.dmm.bootcamp.yatter2025.ui.userlist.bindingmodel.UserListBindingModel

object UserListConverter {
    fun convertToBindingModel(userList: List<User>): List<UserListBindingModel> =
        userList.map { convertToBindingModel(it) }

    fun convertToBindingModel(user: User): UserListBindingModel =
        UserListBindingModel(
            id = user.id.value,
            username = user.username.value,
            displayName = user.displayName,
            note = user.note,
            avatar = user.avatar.toString(),
            followingCount = user.followingCount ?: 0,
            followerCount = user.followerCount ?: 0
        )
}